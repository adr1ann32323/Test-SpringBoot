import { useState, useEffect } from 'react';
import { authService, applicationsService } from '../services/api';
import ApplicationsList from './ApplicationsList';
import CreateApplication from './CreateApplication';
import EvaluateApplication from './EvaluateApplication';

export default function Dashboard() {
  const [activeTab, setActiveTab] = useState('applications');
  const [user, setUser] = useState(null);
  const [applications, setApplications] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    const currentUser = authService.getCurrentUser();
    setUser(currentUser);
    loadApplications();
  }, []);

  const loadApplications = async () => {
    setLoading(true);
    try {
      const data = await applicationsService.getPending();
      setApplications(data);
    } catch (error) {
      console.error('Error loading applications:', error);
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    authService.logout();
    window.location.reload();
  };

  return (
    <div className="min-vh-100 bg-light">
      {/* Navbar */}
      <nav className="navbar navbar-expand-lg navbar-dark bg-primary shadow">
        <div className="container-fluid">
          <a className="navbar-brand fw-bold" href="#">
            🏦 CoopCredit
          </a>
          <div className="d-flex align-items-center">
            <span className="text-white me-3">
              <i className="bi bi-person-circle me-2"></i>
              {user?.username}
            </span>
            <button className="btn btn-outline-light btn-sm" onClick={handleLogout}>
              <i className="bi bi-box-arrow-right me-1"></i>
              Logout
            </button>
          </div>
        </div>
      </nav>

      <div className="container-fluid py-4">
        <div className="row">
          {/* Sidebar */}
          <div className="col-md-3 col-lg-2 mb-4">
            <div className="card shadow-sm">
              <div className="list-group list-group-flush">
                <button
                  className={`list-group-item list-group-item-action ${
                    activeTab === 'applications' ? 'active' : ''
                  }`}
                  onClick={() => setActiveTab('applications')}
                >
                  <i className="bi bi-file-earmark-text me-2"></i>
                  Applications
                </button>
                <button
                  className={`list-group-item list-group-item-action ${
                    activeTab === 'create' ? 'active' : ''
                  }`}
                  onClick={() => setActiveTab('create')}
                >
                  <i className="bi bi-plus-circle me-2"></i>
                  New Application
                </button>
                <button
                  className={`list-group-item list-group-item-action ${
                    activeTab === 'evaluate' ? 'active' : ''
                  }`}
                  onClick={() => setActiveTab('evaluate')}
                >
                  <i className="bi bi-clipboard-check me-2"></i>
                  Evaluate
                </button>
              </div>
            </div>
          </div>

          {/* Main Content */}
          <div className="col-md-9 col-lg-10">
            {activeTab === 'applications' && (
              <ApplicationsList applications={applications} onRefresh={loadApplications} />
            )}
            {activeTab === 'create' && (
              <CreateApplication onSuccess={loadApplications} />
            )}
            {activeTab === 'evaluate' && (
              <EvaluateApplication onSuccess={loadApplications} />
            )}
          </div>
        </div>
      </div>
    </div>
  );
}

