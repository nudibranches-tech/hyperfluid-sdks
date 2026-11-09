// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AlertEventDto {
    pub fired_at: chrono::DateTime<chrono::Utc>,

    pub id: uuid::Uuid,

    pub last_notified_at: Option<chrono::DateTime<chrono::Utc>>,

    pub resolved_at: Option<chrono::DateTime<chrono::Utc>>,

    pub resource_id: String,

    pub resource_name: String,

    pub severity: String,

    pub signal: String,

    pub status: String,

    pub value_pct: f64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AlertEventDto {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        fired_at: chrono::DateTime<chrono::Utc>,
        id: uuid::Uuid,
        resource_id: impl Into<String>,
        resource_name: impl Into<String>,
        severity: impl Into<String>,
        signal: impl Into<String>,
        status: impl Into<String>,
        value_pct: f64,
    ) -> Self {
        Self {
            fired_at,
            id,
            last_notified_at: None,
            resolved_at: None,
            resource_id: resource_id.into(),
            resource_name: resource_name.into(),
            severity: severity.into(),
            signal: signal.into(),
            status: status.into(),
            value_pct,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AlertEventDto {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("fired_at")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.optional("last_notified_at")?;
        let field_3 = fields.optional("resolved_at")?;
        let field_4 = fields.required("resource_id")?;
        let field_5 = fields.required("resource_name")?;
        let field_6 = fields.required("severity")?;
        let field_7 = fields.required("signal")?;
        let field_8 = fields.required("status")?;
        let field_9 = fields.required("value_pct")?;
        let rest = fields.rest()?;
        Ok(Self {
            fired_at: field_0,
            id: field_1,
            last_notified_at: field_2,
            resolved_at: field_3,
            resource_id: field_4,
            resource_name: field_5,
            severity: field_6,
            signal: field_7,
            status: field_8,
            value_pct: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AlertEventDto {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("fired_at", &self.fired_at)?;
        out.put("id", &self.id)?;
        crate::models::codec::put_some(out, "last_notified_at", &self.last_notified_at)?;
        crate::models::codec::put_some(out, "resolved_at", &self.resolved_at)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("resource_name", &self.resource_name)?;
        out.put("severity", &self.severity)?;
        out.put("signal", &self.signal)?;
        out.put("status", &self.status)?;
        out.put("value_pct", &self.value_pct)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AlertEventDto {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AlertEventDto {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
