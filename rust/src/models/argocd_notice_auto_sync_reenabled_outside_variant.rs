// this file is @generated
use super::argocd_generator_kind::ArgocdGeneratorKind;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ArgocdNoticeAutoSyncReenabledOutsideVariant {
    pub kind: String,

    pub origin: ArgocdGeneratorKind,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ArgocdNoticeAutoSyncReenabledOutsideVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(origin: impl Into<ArgocdGeneratorKind>) -> Self {
        Self {
            kind: "auto_sync_reenabled_outside".into(),
            origin: origin.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ArgocdNoticeAutoSyncReenabledOutsideVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("origin")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            origin: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ArgocdNoticeAutoSyncReenabledOutsideVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("origin", &self.origin)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ArgocdNoticeAutoSyncReenabledOutsideVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ArgocdNoticeAutoSyncReenabledOutsideVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
