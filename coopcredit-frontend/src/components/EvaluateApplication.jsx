import { useState, useEffect } from 'react';
import { applicationsService } from '../services/api';

export default function EvaluateApplication({ onSuccess }) {
  const [pendingApps, setPendingApps] = useState([]);
  const [selectedApp, setSelectedApp] = useState(null);
  const [loading, setLoading] = useState(false);
  const [evaluating, setEvaluating] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  useEffect(() => {
    loadPendingApplications();
  }, []);

  const loadPendingApplications = async () => {
    setLoading(true);
    try {
      const data = await applicationsService.getPending();
      setPendingApps(data);
    } catch (err) {
      setError('Failed to load pending applications');
    } finally {
      setLoading(false);
    }
  };

  const handleEvaluate = async (appId) => {
    setEvaluating(true);
    setError('');
    setSuccess('');

    try {
      const result = await applicationsService.evaluate(appId);
      setSuccess(`Application #${appId} evaluated: ${result.status}`);
      await loadPendingApplications();
      setSelectedApp(null);
      if (onSuccess) onSuccess();
    } catch (err) {
      setError(err.message || 'Failed to evaluate application');
    } finally {
      setEvaluating(false);
    }
  };

  const formatCurrency = (amount) => {
    return new Intl.NumberFormat('es-CO', {
      style: 'currency',
      currency: 'COP',
      minimumFractionDigits: 0,
    }).format(amount);
  };

  const formatDate = (dateString) => {
    return new Date(dateString).toLocaleDateString('es-CO');
  };

  return (
    <div className="card shadow-sm">
      <div className="card-header bg-white py-3">
        <div className="d-flex justify-content-between align-items-center">
          <h5 className="mb-0 fw-bold">
            <i className="bi bi-clipboard-check me-2"></i>
            Evaluate Credit Applications
          </h5>
          <button
            className="btn btn-sm btn-outline-primary"
            onClick={loadPendingApplications}
            disabled={loading}
          >
            <i className="bi bi-arrow-clockwise me-1"></i>
            Refresh
          </button>
        </div>
      </div>

      <div className="card-body">
        {error && (
          <div className="alert alert-danger alert-dismissible fade show">
            <i className="bi bi-exclamation-triangle-fill me-2"></i>
            {error}
            <button type="button" className="btn-close" onClick={() => setError('')}></button>
          </div>
        )}

        {success && (
          <div className="alert alert-success alert-dismissible fade show">
            <i className="bi bi-check-circle-fill me-2"></i>
            {success}
            <button type="button" className="btn-close" onClick={() => setSuccess('')}></button>
          </div>
        )}

        {loading ? (
          <div className="text-center py-5">
            <div className="spinner-border text-primary" role="status">
              <span className="visually-hidden">Loading...</span>
            </div>
          </div>
        ) : pendingApps.length === 0 ? (
          <div className="text-center py-5 text-muted">
            <i className="bi bi-inbox display-4 d-block mb-3"></i>
            <p>No pending applications to evaluate</p>
          </div>
        ) : (
          <div className="row g-3">
            {pendingApps.map((app) => (
              <div key={app.id} className="col-12">
                <div className="card border">
                  <div className="card-body">
                    <div className="row align-items-center">
                      <div className="col-md-8">
                        <h6 className="fw-bold mb-2">
                          Application #{app.id}
                          <span className="badge bg-warning text-dark ms-2">PENDING</span>
                        </h6>
                        <div className="row g-2 small">
                          <div className="col-md-6">
                            <strong>Affiliate:</strong> {app.affiliate?.name}
                          </div>
                          <div className="col-md-6">
                            <strong>Document:</strong> {app.affiliate?.document}
                          </div>
                          <div className="col-md-6">
                            <strong>Amount:</strong>{' '}
                            <span className="text-success fw-semibold">
                              {formatCurrency(app.requestedAmount)}
                            </span>
                          </div>
                          <div className="col-md-6">
                            <strong>Term:</strong> {app.term} months
                          </div>
                          <div className="col-md-6">
                            <strong>Rate:</strong> {app.proposedRate}%
                          </div>
                          <div className="col-md-6">
                            <strong>Date:</strong> {formatDate(app.applicationDate)}
                          </div>
                        </div>
                      </div>
                      <div className="col-md-4 text-end">
                        <button
                          className="btn btn-outline-info btn-sm mb-2 w-100"
                          onClick={() => setSelectedApp(app)}
                        >
                          <i className="bi bi-eye me-1"></i>
                          View Details
                        </button>
                        <button
                          className="btn btn-primary btn-sm w-100"
                          onClick={() => handleEvaluate(app.id)}
                          disabled={evaluating}
                        >
                          {evaluating ? (
                            <>
                              <span className="spinner-border spinner-border-sm me-1"></span>
                              Evaluating...
                            </>
                          ) : (
                            <>
                              <i className="bi bi-check-circle me-1"></i>
                              Evaluate Now
                            </>
                          )}
                        </button>
                      </div>
                    </div>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}
      </div>

      {/* Detail Modal */}
      {selectedApp && (
        <div
          className="modal show d-block"
          tabIndex="-1"
          style={{ backgroundColor: 'rgba(0,0,0,0.5)' }}
        >
          <div className="modal-dialog modal-lg">
            <div className="modal-content">
              <div className="modal-header">
                <h5 className="modal-title">
                  Application Details #{selectedApp.id}
                </h5>
                <button
                  type="button"
                  className="btn-close"
                  onClick={() => setSelectedApp(null)}
                ></button>
              </div>
              <div className="modal-body">
                <div className="row g-3">
                  <div className="col-md-6">
                    <strong>Affiliate Name:</strong>
                    <p>{selectedApp.affiliate?.name}</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Document:</strong>
                    <p>{selectedApp.affiliate?.document}</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Salary:</strong>
                    <p className="fw-bold">
                      {formatCurrency(selectedApp.affiliate?.salary)}
                    </p>
                  </div>
                  <div className="col-md-6">
                    <strong>Status:</strong>
                    <p>
                      <span className="badge bg-success">
                        {selectedApp.affiliate?.status}
                      </span>
                    </p>
                  </div>
                  <div className="col-12">
                    <hr />
                  </div>
                  <div className="col-md-6">
                    <strong>Requested Amount:</strong>
                    <p className="text-success fw-bold fs-5">
                      {formatCurrency(selectedApp.requestedAmount)}
                    </p>
                  </div>
                  <div className="col-md-6">
                    <strong>Term:</strong>
                    <p className="fs-5">{selectedApp.term} months</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Proposed Rate:</strong>
                    <p className="fs-5">{selectedApp.proposedRate}%</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Application Date:</strong>
                    <p>{formatDate(selectedApp.applicationDate)}</p>
                  </div>
                  <div className="col-12">
                    <div className="alert alert-info">
                      <i className="bi bi-info-circle-fill me-2"></i>
                      <strong>Evaluation Process:</strong> The system will automatically:
                      <ul className="mb-0 mt-2">
                        <li>Validate affiliate status and seniority</li>
                        <li>Call external risk central service</li>
                        <li>Check maximum credit amount (salary × 10)</li>
                        <li>Validate payment-to-income ratio (max 40%)</li>
                        <li>Approve or reject based on all criteria</li>
                      </ul>
                    </div>
                  </div>
                </div>
              </div>
              <div className="modal-footer">
                <button
                  type="button"
                  className="btn btn-secondary"
                  onClick={() => setSelectedApp(null)}
                >
                  Close
                </button>
                <button
                  type="button"
                  className="btn btn-primary"
                  onClick={() => {
                    handleEvaluate(selectedApp.id);
                  }}
                  disabled={evaluating}
                >
                  {evaluating ? (
                    <>
                      <span className="spinner-border spinner-border-sm me-1"></span>
                      Evaluating...
                    </>
                  ) : (
                    <>
                      <i className="bi bi-check-circle me-1"></i>
                      Evaluate Application
                    </>
                  )}
                </button>
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

