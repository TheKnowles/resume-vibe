<template>
  <div>
    <div class="d-flex justify-content-between align-items-center mb-4">
      <h1>My Resumes</h1>
      <router-link to="/create" class="btn btn-primary">
        <i class="fas fa-plus"></i> Create New Resume
      </router-link>
    </div>

    <div v-if="loading" class="text-center">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
    </div>

    <div v-else-if="resumes.length === 0" class="text-center">
      <p class="text-muted">No resumes found. Create your first resume!</p>
      <router-link to="/create" class="btn btn-primary">Get Started</router-link>
    </div>

    <div v-else class="row">
      <div v-for="resume in resumes" :key="resume.id" class="col-md-6 col-lg-4 mb-4">
        <div class="card">
          <div class="card-body">
            <h5 class="card-title">{{ resume.firstName }} {{ resume.lastName }}</h5>
            <p class="card-text text-muted">{{ resume.email }}</p>
            <p class="card-text">
              <small class="text-muted">
                Updated: {{ formatDate(resume.updatedAt) }}
              </small>
            </p>
            <div class="btn-group" role="group">
              <router-link :to="`/edit/${resume.id}`" class="btn btn-outline-primary btn-sm">
                Edit
              </router-link>
              <button @click="downloadPDF(resume.id)" class="btn btn-outline-success btn-sm">
                PDF
              </button>
              <button @click="downloadDOCX(resume.id)" class="btn btn-outline-info btn-sm">
                DOCX
              </button>
              <button @click="deleteResume(resume.id)" class="btn btn-outline-danger btn-sm">
                Delete
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { resumeService } from '../services/api'

export default {
  name: 'Home',
  data() {
    return {
      resumes: [],
      loading: true
    }
  },
  async mounted() {
    await this.fetchResumes()
  },
  methods: {
    async fetchResumes() {
      try {
        this.loading = true
        const response = await resumeService.getAllResumes()
        this.resumes = response.data
      } catch (error) {
        console.error('Error fetching resumes:', error)
        alert('Error loading resumes')
      } finally {
        this.loading = false
      }
    },
    async deleteResume(id) {
      if (confirm('Are you sure you want to delete this resume?')) {
        try {
          await resumeService.deleteResume(id)
          this.resumes = this.resumes.filter(resume => resume.id !== id)
        } catch (error) {
          console.error('Error deleting resume:', error)
          alert('Error deleting resume')
        }
      }
    },
    async downloadPDF(id) {
      try {
        const response = await resumeService.downloadPDF(id)
        const url = window.URL.createObjectURL(new Blob([response.data]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', 'resume.pdf')
        document.body.appendChild(link)
        link.click()
        link.remove()
        window.URL.revokeObjectURL(url)
      } catch (error) {
        console.error('Error downloading PDF:', error)
        alert('Error downloading PDF')
      }
    },
    async downloadDOCX(id) {
      try {
        const response = await resumeService.downloadDOCX(id)
        const url = window.URL.createObjectURL(new Blob([response.data]))
        const link = document.createElement('a')
        link.href = url
        link.setAttribute('download', 'resume.docx')
        document.body.appendChild(link)
        link.click()
        link.remove()
        window.URL.revokeObjectURL(url)
      } catch (error) {
        console.error('Error downloading DOCX:', error)
        alert('Error downloading DOCX')
      }
    },
    formatDate(dateString) {
      return new Date(dateString).toLocaleDateString()
    }
  }
}
</script>