import { useState } from 'react';
import { applicationsService } from '../services/api';

export default function CreateApplication({ onSuccess }) {
  const [formData, setFormData] = useState({
    affiliateId: '',
    requestedAmount: '',
    term: '36',
    proposedRate: '12.5',
  });
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setSuccess(false);
    setLoading(true);

    try {
      await applicationsService.create({
        ...formData,
        affiliateId: parseInt(formData.affiliateId),
        requestedAmount: parseFloat(formData.requestedAmount),
        term: parseInt(formData.term),
        proposedRate: parseFloat(formData.proposedRate),
      });

      setSuccess(true);
      setFormData({
        affiliateId: '',
        requestedAmount: '',
        term: '36',
        proposedRate: '12.5',
      });

      if (onSuccess) onSuccess();
    } catch (err) {
      setError(err.message || 'Failed to create application');
    } finally {
      setLoading(false);
    }
  };

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  return (
    <div className="card shadow-sm">
      <div className="card-header bg-white py-3">
        <h5 className="mb-0 fw-bold">
          <i className="bi bi-plus-circle me-2"></i>
          Create New Credit Application
        </h5>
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
            Application created successfully!
            <button type="button" className="btn-close" onClick={() => setSuccess(false)}></button>
          </div>
        )}

        <form onSubmit={handleSubmit}>
          <div className="row g-3">
            <div className="col-md-6">
              <label className="form-label fw-semibold">
                <i className="bi bi-person me-1"></i>
                Affiliate ID
              </label>
              <input
                type="number"
                name="affiliateId"
                className="form-control"
                value={formData.affiliateId}
                onChange={handleChange}
                required
                placeholder="Enter affiliate ID (e.g., 1)"
              />
              <div className="form-text">The ID of the existing affiliate</div>
            </div>

            <div className="col-md-6">
              <label className="form-label fw-semibold">
                <i className="bi bi-cash me-1"></i>
                Requested Amount (COP)
              </label>
              <input
                type="number"
                name="requestedAmount"
                className="form-control"
                value={formData.requestedAmount}
                onChange={handleChange}
                required
                min="100000"
                step="100000"
                placeholder="e.g., 10000000"
              />
              <div className="form-text">Minimum: $100,000 COP</div>
            </div>

            <div className="col-md-6">
              <label className="form-label fw-semibold">
                <i className="bi bi-calendar-range me-1"></i>
                Term (months)
              </label>
              <select
                name="term"
                className="form-select"
                value={formData.term}
                onChange={handleChange}
                required
              >
                <option value="12">12 months</option>
                <option value="24">24 months</option>
                <option value="36">36 months</option>
                <option value="48">48 months</option>
                <option value="60">60 months</option>
              </select>
            </div>

            <div className="col-md-6">
              <label className="form-label fw-semibold">
                <i className="bi bi-percent me-1"></i>
                Proposed Rate (%)
              </label>
              <input
                type="number"
                name="proposedRate"
                className="form-control"
                value={formData.proposedRate}
                onChange={handleChange}
                required
                min="1"
                max="30"
                step="0.1"
                placeholder="e.g., 12.5"
              />
              <div className="form-text">Annual interest rate (1-30%)</div>
            </div>

            <div className="col-12">
              <div className="alert alert-info">
                <i className="bi bi-info-circle-fill me-2"></i>
                <strong>Note:</strong> The application will be created with PENDING status and can be evaluated by analysts.
              </div>
            </div>

            <div className="col-12">
              <button
                type="submit"
                className="btn btn-primary btn-lg w-100"
                disabled={loading}
              >
                {loading ? (
                  <>
                    <span className="spinner-border spinner-border-sm me-2"></span>
                    Creating...
                  </>
                ) : (
                  <>
                    <i className="bi bi-check-lg me-2"></i>
                    Create Application
                  </>
                )}
              </button>
            </div>
          </div>
        </form>
      </div>
    </div>
  );
}

