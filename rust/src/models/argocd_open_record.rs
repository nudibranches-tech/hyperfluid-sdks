// this file is @generated
use super::argocd_open_record_kind::ArgocdOpenRecordKind;

/// A pause or a revision override Hyperfluid still holds open.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdOpenRecord {
    pub argo_instance: String,

    pub at: chrono::DateTime<chrono::Utc>,

    pub by_name: String,

    pub harbor_id: uuid::Uuid,

    pub kind: ArgocdOpenRecordKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdOpenRecord {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        argo_instance: impl Into<String>,
        at: chrono::DateTime<chrono::Utc>,
        by_name: impl Into<String>,
        harbor_id: uuid::Uuid,
        kind: impl Into<ArgocdOpenRecordKind>,
    ) -> Self {
        Self {
            argo_instance: argo_instance.into(),
            at,
            by_name: by_name.into(),
            harbor_id,
            kind: kind.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdOpenRecord {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("argo_instance")?;
        let field_1 = fields.required("at")?;
        let field_2 = fields.required("by_name")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.required("kind")?;
        let rest = fields.rest()?;
        Ok(Self {
            argo_instance: field_0,
            at: field_1,
            by_name: field_2,
            harbor_id: field_3,
            kind: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdOpenRecord {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("argo_instance", &self.argo_instance)?;
        out.put("at", &self.at)?;
        out.put("by_name", &self.by_name)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("kind", &self.kind)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdOpenRecord {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdOpenRecord {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
