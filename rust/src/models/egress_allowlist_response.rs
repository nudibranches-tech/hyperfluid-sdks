// this file is @generated

/// An `EgressAllowlist` CR as returned by the harbor-scoped egress-allowlists API.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct EgressAllowlistResponse {
    /// RFC 3339 creation timestamp, straight off `metadata.creationTimestamp`
    /// (same string-passthrough as `buckets::HFBucketView::created_at` — avoids
    /// a `k8s_openapi::jiff` <-> `chrono` conversion for a display-only field).
    pub created_at: Option<String>,

    pub description: Option<String>,

    pub display_name: Option<String>,

    pub fqdns: Vec<String>,

    /// Kubernetes CRD name — the identifier referenced from
    /// `DevWorkstation.spec.network.allowlists`.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl EgressAllowlistResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(fqdns: Vec<String>, name: impl Into<String>) -> Self {
        Self {
            created_at: None,
            description: None,
            display_name: None,
            fqdns,
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for EgressAllowlistResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("created_at")?;
        let field_1 = fields.optional("description")?;
        let field_2 = fields.optional("display_name")?;
        let field_3 = fields.required("fqdns")?;
        let field_4 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            created_at: field_0,
            description: field_1,
            display_name: field_2,
            fqdns: field_3,
            name: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for EgressAllowlistResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "created_at", &self.created_at)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("fqdns", &self.fqdns)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for EgressAllowlistResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for EgressAllowlistResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
