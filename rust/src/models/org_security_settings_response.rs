// this file is @generated

/// Response for organization security settings.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgSecuritySettingsResponse {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub office_hours_enabled: bool,

    pub office_hours_end_utc: Option<String>,

    pub office_hours_start_utc: Option<String>,

    pub organization_id: uuid::Uuid,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    pub zero_trust_mode: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgSecuritySettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        office_hours_enabled: bool,
        organization_id: uuid::Uuid,
        updated_at: chrono::DateTime<chrono::Utc>,
        zero_trust_mode: bool,
    ) -> Self {
        Self {
            created_at,
            office_hours_enabled,
            office_hours_end_utc: None,
            office_hours_start_utc: None,
            organization_id,
            updated_at,
            zero_trust_mode,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgSecuritySettingsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("office_hours_enabled")?;
        let field_2 = fields.optional("office_hours_end_utc")?;
        let field_3 = fields.optional("office_hours_start_utc")?;
        let field_4 = fields.required("organization_id")?;
        let field_5 = fields.required("updated_at")?;
        let field_6 = fields.required("zero_trust_mode")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            office_hours_enabled: field_1,
            office_hours_end_utc: field_2,
            office_hours_start_utc: field_3,
            organization_id: field_4,
            updated_at: field_5,
            zero_trust_mode: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgSecuritySettingsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("office_hours_enabled", &self.office_hours_enabled)?;
        crate::models::codec::put_some(out, "office_hours_end_utc", &self.office_hours_end_utc)?;
        crate::models::codec::put_some(
            out,
            "office_hours_start_utc",
            &self.office_hours_start_utc,
        )?;
        out.put("organization_id", &self.organization_id)?;
        out.put("updated_at", &self.updated_at)?;
        out.put("zero_trust_mode", &self.zero_trust_mode)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgSecuritySettingsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgSecuritySettingsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
