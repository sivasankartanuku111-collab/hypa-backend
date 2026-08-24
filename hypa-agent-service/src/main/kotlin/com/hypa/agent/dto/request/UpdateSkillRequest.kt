package com.hypa.agent.dto.request


data class UpdateSkillRequest(

    val skillName: String,

    val skillLevel: String,

    val experienceYears: Int,

    val description: String?
)