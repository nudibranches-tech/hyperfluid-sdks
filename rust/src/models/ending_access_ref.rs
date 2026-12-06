// this file is @generated

/// An access that ends soon, by a request of the caller.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EndingAccessRef {
    pub ends_at: chrono::DateTime<chrono::Utc>,

    /// What the console labels the row with: the permission key, or
    /// `role:<role id>` for a role.
    pub label_key: String,

    /// The request that wrote the access.
    pub request_id: uuid::Uuid,

    /// The scope the access is limited to; `*` for the whole organization.
    pub scope_path: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EndingAccessRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        ends_at: chrono::DateTime<chrono::Utc>,
        label_key: impl Into<String>,
        request_id: uuid::Uuid,
        scope_path: impl Into<String>,
    ) -> Self {
        Self {
            ends_at,
            label_key: label_key.into(),
            request_id,
            scope_path: scope_path.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EndingAccessRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("ends_at")?;
        let field_1 = fields.required("label_key")?;
        let field_2 = fields.required("request_id")?;
        let field_3 = fields.required("scope_path")?;
        let rest = fields.rest()?;
        Ok(Self {
            ends_at: field_0,
            label_key: field_1,
            request_id: field_2,
            scope_path: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EndingAccessRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("ends_at", &self.ends_at)?;
        out.put("label_key", &self.label_key)?;
        out.put("request_id", &self.request_id)?;
        out.put("scope_path", &self.scope_path)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EndingAccessRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EndingAccessRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
