// this file is @generated

/// A GPU consumer on a node. Attribution (workload name, namespace, org) is
/// present only when the caller may see it; otherwise `redacted` is `true` and
/// the identifying fields are `null` — the UI renders "in use by another
/// tenant". The `gpu_count` is always present so allocation totals balance.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct GpuConsumerView {
    /// GPUs this consumer holds on the node.
    pub gpu_count: i32,

    /// Consumer namespace — `null` when redacted.
    pub namespace: Option<String>,

    /// Owning organization id — `null` when redacted.
    pub organization_id: Option<String>,

    /// Owner kind (InferenceService | ModelServing | DevWorkstation |
    /// Deployment | Pod) — `null` when redacted.
    pub owner_kind: Option<String>,

    /// Owner workload name — `null` when redacted.
    pub owner_name: Option<String>,

    /// `true` when this consumer belongs to another tenant and its attribution
    /// has been redacted.
    pub redacted: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl GpuConsumerView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(gpu_count: i32, redacted: bool) -> Self {
        Self {
            gpu_count,
            namespace: None,
            organization_id: None,
            owner_kind: None,
            owner_name: None,
            redacted,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for GpuConsumerView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("gpu_count")?;
        let field_1 = fields.optional("namespace")?;
        let field_2 = fields.optional("organization_id")?;
        let field_3 = fields.optional("owner_kind")?;
        let field_4 = fields.optional("owner_name")?;
        let field_5 = fields.required("redacted")?;
        let rest = fields.rest()?;
        Ok(Self {
            gpu_count: field_0,
            namespace: field_1,
            organization_id: field_2,
            owner_kind: field_3,
            owner_name: field_4,
            redacted: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for GpuConsumerView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("gpu_count", &self.gpu_count)?;
        crate::models::codec::put_some(out, "namespace", &self.namespace)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "owner_kind", &self.owner_kind)?;
        crate::models::codec::put_some(out, "owner_name", &self.owner_name)?;
        out.put("redacted", &self.redacted)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for GpuConsumerView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for GpuConsumerView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
