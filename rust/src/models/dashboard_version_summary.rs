// this file is @generated

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DashboardVersionSummary {
    pub created_at: chrono::DateTime<chrono::Utc>,

    pub created_by: uuid::Uuid,

    pub name: String,

    pub version_no: i32,

    pub widget_count: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DashboardVersionSummary {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        created_at: chrono::DateTime<chrono::Utc>,
        created_by: uuid::Uuid,
        name: impl Into<String>,
        version_no: i32,
        widget_count: i64,
    ) -> Self {
        Self {
            created_at,
            created_by,
            name: name.into(),
            version_no,
            widget_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DashboardVersionSummary {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("created_at")?;
        let field_1 = fields.required("created_by")?;
        let field_2 = fields.required("name")?;
        let field_3 = fields.required("version_no")?;
        let field_4 = fields.required("widget_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            created_by: field_1,
            name: field_2,
            version_no: field_3,
            widget_count: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DashboardVersionSummary {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("created_at", &self.created_at)?;
        out.put("created_by", &self.created_by)?;
        out.put("name", &self.name)?;
        out.put("version_no", &self.version_no)?;
        out.put("widget_count", &self.widget_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DashboardVersionSummary {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DashboardVersionSummary {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
