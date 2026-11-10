// this file is @generated
use super::workload_kind::WorkloadKind;

/// A `(namespace, kind, name)` identity for cross-referencing a workload
/// without repeating its whole row.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkloadRef {
    pub harbor_id: Option<uuid::Uuid>,

    pub harbor_slug: Option<String>,

    pub kind: WorkloadKind,

    pub name: String,

    pub namespace: String,

    pub organization_id: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadRef {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<WorkloadKind>,
        name: impl Into<String>,
        namespace: impl Into<String>,
    ) -> Self {
        Self {
            harbor_id: None,
            harbor_slug: None,
            kind: kind.into(),
            name: name.into(),
            namespace: namespace.into(),
            organization_id: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadRef {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("harbor_id")?;
        let field_1 = fields.optional("harbor_slug")?;
        let field_2 = fields.required("kind")?;
        let field_3 = fields.required("name")?;
        let field_4 = fields.required("namespace")?;
        let field_5 = fields.optional("organization_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            harbor_id: field_0,
            harbor_slug: field_1,
            kind: field_2,
            name: field_3,
            namespace: field_4,
            organization_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadRef {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "harbor_slug", &self.harbor_slug)?;
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadRef {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadRef {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
