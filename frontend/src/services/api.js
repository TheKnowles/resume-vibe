import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
})

export const resumeService = {
  getAllResumes() {
    return api.get('/resumes')
  },

  getResumeById(id) {
    return api.get(`/resumes/${id}`)
  },

  createResume(resume) {
    return api.post('/resumes', resume)
  },

  updateResume(id, resume) {
    return api.put(`/resumes/${id}`, resume)
  },

  deleteResume(id) {
    return api.delete(`/resumes/${id}`)
  },

  downloadPDF(id) {
    return api.get(`/documents/${id}/pdf`, {
      responseType: 'blob'
    })
  },

  downloadDOCX(id) {
    return api.get(`/documents/${id}/docx`, {
      responseType: 'blob'
    })
  }
}

export default api