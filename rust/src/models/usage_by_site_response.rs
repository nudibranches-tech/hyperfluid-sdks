// this file is @generated
use super::site_usage::SiteUsage;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct UsageBySiteResponse {
    pub from: chrono::DateTime<chrono::Utc>,

    pub rows: Vec<SiteUsage>,

    pub to: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl UsageBySiteResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        from: chrono::DateTime<chrono::Utc>,
        rows: Vec<SiteUsage>,
        to: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            from,
            rows,
            to,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for UsageBySiteResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("from")?;
        let field_1 = fields.required("rows")?;
        let field_2 = fields.required("to")?;
        let rest = fields.rest()?;
        Ok(Self {
            from: field_0,
            rows: field_1,
            to: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for UsageBySiteResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("from", &self.from)?;
        out.put("rows", &self.rows)?;
        out.put("to", &self.to)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for UsageBySiteResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for UsageBySiteResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
