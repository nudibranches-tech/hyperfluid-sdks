// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgWorkloadScanSettingsResponse {
    pub effective_hours: i32,

    pub org_override_hours: Option<i32>,

    pub platform_effective_hours: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgWorkloadScanSettingsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(effective_hours: i32, platform_effective_hours: i32) -> Self {
        Self {
            effective_hours,
            org_override_hours: None,
            platform_effective_hours,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgWorkloadScanSettingsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("effective_hours")?;
        let field_1 = fields.optional("org_override_hours")?;
        let field_2 = fields.required("platform_effective_hours")?;
        let rest = fields.rest()?;
        Ok(Self {
            effective_hours: field_0,
            org_override_hours: field_1,
            platform_effective_hours: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgWorkloadScanSettingsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("effective_hours", &self.effective_hours)?;
        crate::models::codec::put_some(out, "org_override_hours", &self.org_override_hours)?;
        out.put("platform_effective_hours", &self.platform_effective_hours)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgWorkloadScanSettingsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgWorkloadScanSettingsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
