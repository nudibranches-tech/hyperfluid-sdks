// this file is @generated
use super::workload_kind::WorkloadKind;

/// An image a vulnerability was found in.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AffectedImage {
    /// Absent while the cluster has not resolved the image yet.
    pub digest: Option<String>,

    /// The environment's slug; absent for a workload outside any environment.
    pub environment: Option<String>,

    pub image: String,

    pub kind: WorkloadKind,

    pub namespace: String,

    pub workload: String,

    /// Where in the image the package was found: a lockfile, a binary or the
    /// operating system layer.
    pub targets: Vec<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AffectedImage {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        image: impl Into<String>,
        kind: impl Into<WorkloadKind>,
        namespace: impl Into<String>,
        workload: impl Into<String>,
        targets: Vec<String>,
    ) -> Self {
        Self {
            digest: None,
            environment: None,
            image: image.into(),
            kind: kind.into(),
            namespace: namespace.into(),
            workload: workload.into(),
            targets,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AffectedImage {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("digest")?;
        let field_1 = fields.optional("environment")?;
        let field_2 = fields.required("image")?;
        let field_3 = fields.required("kind")?;
        let field_4 = fields.required("namespace")?;
        let field_5 = fields.required("workload")?;
        let field_6 = fields.required("targets")?;
        let rest = fields.rest()?;
        Ok(Self {
            digest: field_0,
            environment: field_1,
            image: field_2,
            kind: field_3,
            namespace: field_4,
            workload: field_5,
            targets: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AffectedImage {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "digest", &self.digest)?;
        crate::models::codec::put_some(out, "environment", &self.environment)?;
        out.put("image", &self.image)?;
        out.put("kind", &self.kind)?;
        out.put("namespace", &self.namespace)?;
        out.put("workload", &self.workload)?;
        out.put("targets", &self.targets)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AffectedImage {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AffectedImage {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
