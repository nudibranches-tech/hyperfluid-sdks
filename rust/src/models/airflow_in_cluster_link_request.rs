// this file is @generated
use super::airflow_link_kind::AirflowLinkKind;

/// One in-cluster egress grant: a service of `kind` named `name` in the
/// environment's Harbor.
#[derive(Clone, Debug, PartialEq)]
pub struct AirflowInClusterLinkRequest {
    pub kind: AirflowLinkKind,

    /// The target's name (its console slug) in the same Harbor.
    pub name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowInClusterLinkRequest {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(kind: impl Into<AirflowLinkKind>, name: impl Into<String>) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AirflowInClusterLinkRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowInClusterLinkRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowInClusterLinkRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowInClusterLinkRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
