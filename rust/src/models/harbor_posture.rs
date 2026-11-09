// this file is @generated

/// Per-harbor posture rollup within one [`OrganizationWorkloadView`] — the
/// SAME field shape as [`OrgPosture`]'s scan-derived counts, scoped one level
/// narrower (harbor instead of org/platform/unattributed).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborPosture {
    pub critical: i64,

    pub exposed_with_critical: i64,

    pub fixable: i64,

    pub harbor_id: uuid::Uuid,

    pub harbor_slug: Option<String>,

    pub high: i64,

    pub images: i64,

    pub no_policy: i64,

    pub stale_scans: i64,

    pub workloads: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborPosture {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        critical: i64,
        exposed_with_critical: i64,
        fixable: i64,
        harbor_id: uuid::Uuid,
        high: i64,
        images: i64,
        no_policy: i64,
        stale_scans: i64,
        workloads: i64,
    ) -> Self {
        Self {
            critical,
            exposed_with_critical,
            fixable,
            harbor_id,
            harbor_slug: None,
            high,
            images,
            no_policy,
            stale_scans,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborPosture {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("critical")?;
        let field_1 = fields.required("exposed_with_critical")?;
        let field_2 = fields.required("fixable")?;
        let field_3 = fields.required("harbor_id")?;
        let field_4 = fields.optional("harbor_slug")?;
        let field_5 = fields.required("high")?;
        let field_6 = fields.required("images")?;
        let field_7 = fields.required("no_policy")?;
        let field_8 = fields.required("stale_scans")?;
        let field_9 = fields.required("workloads")?;
        let rest = fields.rest()?;
        Ok(Self {
            critical: field_0,
            exposed_with_critical: field_1,
            fixable: field_2,
            harbor_id: field_3,
            harbor_slug: field_4,
            high: field_5,
            images: field_6,
            no_policy: field_7,
            stale_scans: field_8,
            workloads: field_9,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborPosture {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("critical", &self.critical)?;
        out.put("exposed_with_critical", &self.exposed_with_critical)?;
        out.put("fixable", &self.fixable)?;
        out.put("harbor_id", &self.harbor_id)?;
        crate::models::codec::put_some(out, "harbor_slug", &self.harbor_slug)?;
        out.put("high", &self.high)?;
        out.put("images", &self.images)?;
        out.put("no_policy", &self.no_policy)?;
        out.put("stale_scans", &self.stale_scans)?;
        out.put("workloads", &self.workloads)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborPosture {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborPosture {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
