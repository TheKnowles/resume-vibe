<template>
  <div>
    <h1 class="mb-4">Create New Resume</h1>
    <ResumeForm
      :loading="loading"
      @submit="createResume"
    />
  </div>
</template>

<script>
import ResumeForm from '../components/ResumeForm.vue'
import { resumeService } from '../services/api'

export default {
  name: 'CreateResume',
  components: {
    ResumeForm
  },
  data() {
    return {
      loading: false
    }
  },
  methods: {
    async createResume(resumeData) {
      try {
        this.loading = true
        await resumeService.createResume(resumeData)
        this.$router.push('/')
      } catch (error) {
        console.error('Error creating resume:', error)
        alert('Error creating resume')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>