<template>
  <div class="resume-form">
    <form @submit.prevent="handleSubmit">
      <!-- Personal Information -->
      <div class="card mb-4">
        <div class="card-header">
          <h5 class="mb-0">Personal Information</h5>
        </div>
        <div class="card-body">
          <div class="row">
            <div class="col-md-6">
              <div class="mb-3">
                <label class="form-label">First Name *</label>
                <input
                  type="text"
                  class="form-control"
                  v-model="resume.firstName"
                  required
                >
              </div>
            </div>
            <div class="col-md-6">
              <div class="mb-3">
                <label class="form-label">Last Name *</label>
                <input
                  type="text"
                  class="form-control"
                  v-model="resume.lastName"
                  required
                >
              </div>
            </div>
          </div>
          <div class="row">
            <div class="col-md-6">
              <div class="mb-3">
                <label class="form-label">Email</label>
                <input
                  type="email"
                  class="form-control"
                  v-model="resume.email"
                >
              </div>
            </div>
            <div class="col-md-6">
              <div class="mb-3">
                <label class="form-label">Phone</label>
                <input
                  type="tel"
                  class="form-control"
                  v-model="resume.phone"
                >
              </div>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-label">Address</label>
            <input
              type="text"
              class="form-control"
              v-model="resume.address"
            >
          </div>
          <div class="mb-3">
            <label class="form-label">Summary</label>
            <textarea
              class="form-control"
              rows="4"
              v-model="resume.summary"
            ></textarea>
          </div>
        </div>
      </div>

      <!-- Experience -->
      <div class="card mb-4">
        <div class="card-header d-flex justify-content-between align-items-center">
          <h5 class="mb-0">Work Experience</h5>
          <button type="button" class="btn btn-sm btn-outline-primary" @click="addExperience">
            Add Experience
          </button>
        </div>
        <div class="card-body">
          <div v-for="(experience, index) in resume.experiences" :key="index" class="mb-4">
            <div class="d-flex justify-content-between align-items-center mb-2">
              <h6>Experience {{ index + 1 }}</h6>
              <button
                type="button"
                class="btn btn-sm btn-outline-danger"
                @click="removeExperience(index)"
              >
                Remove
              </button>
            </div>
            <div class="row">
              <div class="col-md-6">
                <div class="mb-3">
                  <label class="form-label">Job Title</label>
                  <input
                    type="text"
                    class="form-control"
                    v-model="experience.jobTitle"
                  >
                </div>
              </div>
              <div class="col-md-6">
                <div class="mb-3">
                  <label class="form-label">Company</label>
                  <input
                    type="text"
                    class="form-control"
                    v-model="experience.company"
                  >
                </div>
              </div>
            </div>
            <div class="row">
              <div class="col-md-4">
                <div class="mb-3">
                  <label class="form-label">Location</label>
                  <input
                    type="text"
                    class="form-control"
                    v-model="experience.location"
                  >
                </div>
              </div>
              <div class="col-md-4">
                <div class="mb-3">
                  <label class="form-label">Start Date</label>
                  <input
                    type="date"
                    class="form-control"
                    v-model="experience.startDate"
                  >
                </div>
              </div>
              <div class="col-md-4">
                <div class="mb-3">
                  <label class="form-label">End Date</label>
                  <input
                    type="date"
                    class="form-control"
                    v-model="experience.endDate"
                  >
                </div>
              </div>
            </div>
            <div class="mb-3">
              <label class="form-label">Description</label>
              <textarea
                class="form-control"
                rows="3"
                v-model="experience.description"
              ></textarea>
            </div>
            <hr v-if="index < resume.experiences.length - 1">
          </div>
        </div>
      </div>

      <!-- Education -->
      <div class="card mb-4">
        <div class="card-header d-flex justify-content-between align-items-center">
          <h5 class="mb-0">Education</h5>
          <button type="button" class="btn btn-sm btn-outline-primary" @click="addEducation">
            Add Education
          </button>
        </div>
        <div class="card-body">
          <div v-for="(education, index) in resume.educations" :key="index" class="mb-4">
            <div class="d-flex justify-content-between align-items-center mb-2">
              <h6>Education {{ index + 1 }}</h6>
              <button
                type="button"
                class="btn btn-sm btn-outline-danger"
                @click="removeEducation(index)"
              >
                Remove
              </button>
            </div>
            <div class="row">
              <div class="col-md-6">
                <div class="mb-3">
                  <label class="form-label">Institution</label>
                  <input
                    type="text"
                    class="form-control"
                    v-model="education.institution"
                  >
                </div>
              </div>
              <div class="col-md-6">
                <div class="mb-3">
                  <label class="form-label">Degree</label>
                  <input
                    type="text"
                    class="form-control"
                    v-model="education.degree"
                  >
                </div>
              </div>
            </div>
            <div class="row">
              <div class="col-md-4">
                <div class="mb-3">
                  <label class="form-label">Field of Study</label>
                  <input
                    type="text"
                    class="form-control"
                    v-model="education.fieldOfStudy"
                  >
                </div>
              </div>
              <div class="col-md-3">
                <div class="mb-3">
                  <label class="form-label">Start Date</label>
                  <input
                    type="date"
                    class="form-control"
                    v-model="education.startDate"
                  >
                </div>
              </div>
              <div class="col-md-3">
                <div class="mb-3">
                  <label class="form-label">End Date</label>
                  <input
                    type="date"
                    class="form-control"
                    v-model="education.endDate"
                  >
                </div>
              </div>
              <div class="col-md-2">
                <div class="mb-3">
                  <label class="form-label">GPA</label>
                  <input
                    type="text"
                    class="form-control"
                    v-model="education.gpa"
                  >
                </div>
              </div>
            </div>
            <hr v-if="index < resume.educations.length - 1">
          </div>
        </div>
      </div>

      <!-- Skills -->
      <div class="card mb-4">
        <div class="card-header d-flex justify-content-between align-items-center">
          <h5 class="mb-0">Skills</h5>
          <button type="button" class="btn btn-sm btn-outline-primary" @click="addSkill">
            Add Skill
          </button>
        </div>
        <div class="card-body">
          <div class="row">
            <div
              v-for="(skill, index) in resume.skills"
              :key="index"
              class="col-md-6 mb-3"
            >
              <div class="input-group">
                <input
                  type="text"
                  class="form-control"
                  placeholder="Skill name"
                  v-model="skill.name"
                >
                <button
                  type="button"
                  class="btn btn-outline-danger"
                  @click="removeSkill(index)"
                >
                  ×
                </button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- Submit Buttons -->
      <div class="d-flex justify-content-between">
        <router-link to="/" class="btn btn-secondary">Cancel</router-link>
        <button type="submit" class="btn btn-primary" :disabled="loading">
          <span v-if="loading" class="spinner-border spinner-border-sm me-2" role="status"></span>
          {{ editMode ? 'Update Resume' : 'Create Resume' }}
        </button>
      </div>
    </form>
  </div>
</template>

<script>
export default {
  name: 'ResumeForm',
  props: {
    initialResume: {
      type: Object,
      default: () => ({
        firstName: '',
        lastName: '',
        email: '',
        phone: '',
        address: '',
        summary: '',
        experiences: [],
        educations: [],
        skills: []
      })
    },
    editMode: {
      type: Boolean,
      default: false
    },
    loading: {
      type: Boolean,
      default: false
    }
  },
  data() {
    return {
      resume: { ...this.initialResume }
    }
  },
  watch: {
    initialResume: {
      handler(newVal) {
        this.resume = { ...newVal }
      },
      deep: true
    }
  },
  methods: {
    addExperience() {
      this.resume.experiences.push({
        jobTitle: '',
        company: '',
        location: '',
        startDate: '',
        endDate: '',
        description: ''
      })
    },
    removeExperience(index) {
      this.resume.experiences.splice(index, 1)
    },
    addEducation() {
      this.resume.educations.push({
        institution: '',
        degree: '',
        fieldOfStudy: '',
        startDate: '',
        endDate: '',
        gpa: ''
      })
    },
    removeEducation(index) {
      this.resume.educations.splice(index, 1)
    },
    addSkill() {
      this.resume.skills.push({
        name: '',
        category: '',
        proficiencyLevel: 0
      })
    },
    removeSkill(index) {
      this.resume.skills.splice(index, 1)
    },
    handleSubmit() {
      this.$emit('submit', { ...this.resume })
    }
  }
}
</script>