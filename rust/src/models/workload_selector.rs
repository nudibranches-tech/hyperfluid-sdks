// this file is @generated
use super::workload_kind::WorkloadKind;

/// One workload of an environment, as the workload list names it.
#[derive(Clone, Debug, PartialEq)]
pub struct WorkloadSelector {
    pub kind: WorkloadKind,

    pub name: String,

    pub namespace: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkloadSelector {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        kind: impl Into<WorkloadKind>,
        name: impl Into<String>,
        namespace: impl Into<String>,
    ) -> Self {
        Self {
            kind: kind.into(),
            name: name.into(),
            namespace: namespace.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkloadSelector {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("kind")?;
        let field_1 = fields.required("name")?;
        let field_2 = fields.required("namespace")?;
        let rest = fields.rest()?;
        Ok(Self {
            kind: field_0,
            name: field_1,
            namespace: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkloadSelector {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("kind", &self.kind)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkloadSelector {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkloadSelector {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
