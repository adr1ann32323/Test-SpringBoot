import { useState, useEffect } from 'react';
import { applicationsService } from '../services/api';

export default function ApplicationsList({ applications: initialApplications, onRefresh }) {
  const [applications, setApplications] = useState(initialApplications || []);
  const [loading, setLoading] = useState(false);
  const [selectedApp, setSelectedApp] = useState(null);

  useEffect(() => {
    if (!initialApplications) {
      loadApplications();
    } else {
      setApplications(initialApplications);
    }
  }, [initialApplications]);

  const loadApplications = async () => {
    setLoading(true);
    try {
      const data = await applicationsService.getAll();
      setApplications(data);
    } catch (error) {
      console.error('Error loading applications:', error);
    } finally {
      setLoading(false);
    }
  };

  const getStatusBadge = (status) => {
    const badges = {
      PENDING: 'bg-warning text-dark',
      APPROVED: 'bg-success',
      REJECTED: 'bg-danger',
    };
    return badges[status] || 'bg-secondary';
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
            <i className="bi bi-list-ul me-2"></i>
            Credit Applications
          </h5>
          <button
            className="btn btn-sm btn-outline-primary"
            onClick={onRefresh || loadApplications}
            disabled={loading}
          >
            <i className="bi bi-arrow-clockwise me-1"></i>
            {loading ? 'Loading...' : 'Refresh'}
          </button>
        </div>
      </div>

      <div className="card-body p-0">
        {loading ? (
          <div className="text-center py-5">
            <div className="spinner-border text-primary" role="status">
              <span className="visually-hidden">Loading...</span>
            </div>
          </div>
        ) : applications.length === 0 ? (
          <div className="text-center py-5 text-muted">
            <i className="bi bi-inbox display-4 d-block mb-3"></i>
            <p>No applications found</p>
          </div>
        ) : (
          <div className="table-responsive">
            <table className="table table-hover mb-0">
              <thead className="table-light">
                <tr>
                  <th>ID</th>
                  <th>Affiliate</th>
                  <th>Amount</th>
                  <th>Term</th>
                  <th>Rate</th>
                  <th>Date</th>
                  <th>Status</th>
                  <th>Actions</th>
                </tr>
              </thead>
              <tbody>
                {applications.map((app) => (
                  <tr key={app.id}>
                    <td className="fw-semibold">#{app.id}</td>
                    <td>
                      <div>
                        <div className="fw-semibold">{app.affiliate?.name}</div>
                        <small className="text-muted">{app.affiliate?.document}</small>
                      </div>
                    </td>
                    <td className="fw-semibold text-success">
                      {formatCurrency(app.requestedAmount)}
                    </td>
                    <td>{app.term} months</td>
                    <td>{app.proposedRate}%</td>
                    <td>{formatDate(app.applicationDate)}</td>
                    <td>
                      <span className={`badge ${getStatusBadge(app.status)}`}>
                        {app.status}
                      </span>
                    </td>
                    <td>
                      <button
                        className="btn btn-sm btn-outline-info"
                        onClick={() => setSelectedApp(app)}
                      >
                        <i className="bi bi-eye"></i>
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>

      {/* Detail Modal */}
      {selectedApp && (
        <div className="modal show d-block" tabIndex="-1" style={{backgroundColor: 'rgba(0,0,0,0.5)'}}>
          <div className="modal-dialog modal-lg">
            <div className="modal-content">
              <div className="modal-header">
                <h5 className="modal-title">Application Details #{selectedApp.id}</h5>
                <button
                  type="button"
                  className="btn-close"
                  onClick={() => setSelectedApp(null)}
                ></button>
              </div>
              <div className="modal-body">
                <div className="row g-3">
                  <div className="col-md-6">
                    <strong>Affiliate:</strong>
                    <p>{selectedApp.affiliate?.name}</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Document:</strong>
                    <p>{selectedApp.affiliate?.document}</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Requested Amount:</strong>
                    <p className="text-success fw-bold">{formatCurrency(selectedApp.requestedAmount)}</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Term:</strong>
                    <p>{selectedApp.term} months</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Proposed Rate:</strong>
                    <p>{selectedApp.proposedRate}%</p>
                  </div>
                  <div className="col-md-6">
                    <strong>Application Date:</strong>
                    <p>{formatDate(selectedApp.applicationDate)}</p>
                  </div>
                  <div className="col-12">
                    <strong>Status:</strong>
                    <p>
                      <span className={`badge ${getStatusBadge(selectedApp.status)} fs-6`}>
                        {selectedApp.status}
                      </span>
                    </p>
                  </div>
                  {selectedApp.riskEvaluation && (
                    <>
                      <div className="col-12">
                        <hr />
                        <h6 className="fw-bold">Risk Evaluation</h6>
                      </div>
                      <div className="col-md-6">
                        <strong>Score:</strong>
                        <p className="fw-bold">{selectedApp.riskEvaluation.score}</p>
                      </div>
                      <div className="col-md-6">
                        <strong>Risk Level:</strong>
                        <p>
                          <span className={`badge ${
                            selectedApp.riskEvaluation.riskLevel === 'LOW' ? 'bg-success' :
                            selectedApp.riskEvaluation.riskLevel === 'MEDIUM' ? 'bg-warning text-dark' :
                            'bg-danger'
                          }`}>
                            {selectedApp.riskEvaluation.riskLevel}
                          </span>
                        </p>
                      </div>
                      <div className="col-12">
                        <strong>Detail:</strong>
                        <p className="text-muted">{selectedApp.riskEvaluation.detail}</p>
                      </div>
                    </>
                  )}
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
              </div>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

