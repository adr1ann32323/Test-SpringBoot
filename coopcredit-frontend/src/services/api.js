// API Service - Native Fetch with async/await
const API_BASE_URL = 'http://localhost:8080';

// Helper function for fetch requests
const fetchAPI = async (url, options = {}) => {
  const token = localStorage.getItem('token');

  const defaultHeaders = {
    'Content-Type': 'application/json',
  };

  if (token) {
    defaultHeaders['Authorization'] = `Bearer ${token}`;
  }

  const config = {
    ...options,
    headers: {
      ...defaultHeaders,
      ...options.headers,
    },
  };

  try {
    const response = await fetch(`${API_BASE_URL}${url}`, config);

    // Handle 401 Unauthorized
    if (response.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
      throw new Error('Unauthorized');
    }

    // Handle errors
    if (!response.ok) {
      const error = await response.json().catch(() => ({
        message: 'An error occurred',
      }));
      throw new Error(error.detail || error.message || 'Request failed');
    }

    // Parse JSON response
    return await response.json();
  } catch (error) {
    console.error('API Error:', error);
    throw error;
  }
};

// Auth Service
export const authService = {
  login: async (username, password) => {
    const data = await fetchAPI('/auth/login', {
      method: 'POST',
      body: JSON.stringify({ username, password }),
    });

    if (data.token) {
      localStorage.setItem('token', data.token);
      localStorage.setItem('user', JSON.stringify({ username: data.username }));
    }

    return data;
  },

  register: async (userData) => {
    const data = await fetchAPI('/auth/register', {
      method: 'POST',
      body: JSON.stringify(userData),
    });

    if (data.token) {
      localStorage.setItem('token', data.token);
      localStorage.setItem('user', JSON.stringify({ username: data.username }));
    }

    return data;
  },

  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
  },

  getCurrentUser: () => {
    const user = localStorage.getItem('user');
    return user ? JSON.parse(user) : null;
  },

  isAuthenticated: () => {
    return !!localStorage.getItem('token');
  },
};

// Affiliates Service
export const affiliatesService = {
  getAll: async () => {
    return await fetchAPI('/api/affiliates');
  },

  getById: async (id) => {
    return await fetchAPI(`/api/affiliates/${id}`);
  },

  getByDocument: async (document) => {
    return await fetchAPI(`/api/affiliates/document/${document}`);
  },

  create: async (data) => {
    return await fetchAPI('/api/affiliates', {
      method: 'POST',
      body: JSON.stringify(data),
    });
  },

  update: async (id, data) => {
    return await fetchAPI(`/api/affiliates/${id}`, {
      method: 'PUT',
      body: JSON.stringify(data),
    });
  },
};

// Applications Service
export const applicationsService = {
  getAll: async () => {
    return await fetchAPI('/api/applications');
  },

  getById: async (id) => {
    return await fetchAPI(`/api/applications/${id}`);
  },

  getByAffiliate: async (affiliateId) => {
    return await fetchAPI(`/api/applications/affiliate/${affiliateId}`);
  },

  getPending: async () => {
    return await fetchAPI('/api/applications/pending');
  },

  create: async (data) => {
    return await fetchAPI('/api/applications', {
      method: 'POST',
      body: JSON.stringify(data),
    });
  },

  evaluate: async (id) => {
    return await fetchAPI(`/api/applications/${id}/evaluate`, {
      method: 'POST',
    });
  },
};

export default fetchAPI;
