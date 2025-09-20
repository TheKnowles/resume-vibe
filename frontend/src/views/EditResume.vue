<template>
  <div>
    <div v-if="pageLoading" class="text-center">
      <div class="spinner-border" role="status">
        <span class="visually-hidden">Loading...</span>
      </div>
    </div>
    <div v-else>
      <h1 class="mb-4">Edit Resume</h1>
      <ResumeForm
        :initial-resume="resume"
        :edit-mode="true"
        :loading="loading"
        @submit="updateResume"
      />
    </div>
  </div>
</template>

<script>
import ResumeForm from '../components/ResumeForm.vue'
import { resumeService } from '../services/api'

export default {
  name: 'EditResume',
  components: {
    ResumeForm
  },
  props: {
    id: {
      type: String,
      required: true
    }
  },
  data() {
    return {
      resume: {
        firstName: '',
        lastName: '',
        email: '',
        phone: '',
        address: '',
        summary: '',
        experiences: [],
        educations: [],
        skills: []
      },
      loading: false,
      pageLoading: true
    }
  },
  async mounted() {
    await this.fetchResume()
  },
  methods: {
    async fetchResume() {
      try {
        this.pageLoading = true
        const response = await resumeService.getResumeById(this.id)
        this.resume = response.data
      } catch (error) {
        console.error('Error fetching resume:', error)
        alert('Error loading resume')
        this.$router.push('/')
      } finally {
        this.pageLoading = false
      }
    },
    async updateResume(resumeData) {
      try {
        this.loading = true
        await resumeService.updateResume(this.id, resumeData)
        this.$router.push('/')
      } catch (error) {
        console.error('Error updating resume:', error)
        alert('Error updating resume')
      } finally {
        this.loading = false
      }
    }
  }
}
</script>