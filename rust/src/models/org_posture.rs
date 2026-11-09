// this file is @generated

/// Per-org (or platform/unattributed bucket) aggregate posture tile.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct OrgPosture {
    pub best_risk_tier: i32,

    pub critical: i64,

    pub exposed_with_critical: i64,

    pub fixable: i64,

    pub high: i64,

    pub images: i64,

    pub name: Option<String>,

    pub no_policy: i64,

    pub organization_id: Option<uuid::Uuid>,

    /// `true` for the platform bucket, `false` for unattributed, `None` for a
    /// real organization.
    pub platform: Option<bool>,

    pub slug: Option<String>,

    pub stale_scans: i64,

    pub workloads: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl OrgPosture {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        best_risk_tier: i32,
        critical: i64,
        exposed_with_critical: i64,
        fixable: i64,
        high: i64,
        images: i64,
        no_policy: i64,
        stale_scans: i64,
        workloads: i64,
    ) -> Self {
        Self {
            best_risk_tier,
            critical,
            exposed_with_critical,
            fixable,
            high,
            images,
            name: None,
            no_policy,
            organization_id: None,
            platform: None,
            slug: None,
            stale_scans,
            workloads,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for OrgPosture {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("best_risk_tier")?;
        let field_1 = fields.required("critical")?;
        let field_2 = fields.required("exposed_with_critical")?;
        let field_3 = fields.required("fixable")?;
        let field_4 = fields.required("high")?;
        let field_5 = fields.required("images")?;
        let field_6 = fields.optional("name")?;
        let field_7 = fields.required("no_policy")?;
        let field_8 = fields.optional("organization_id")?;
        let field_9 = fields.optional("platform")?;
        let field_10 = fields.optional("slug")?;
        let field_11 = fields.required("stale_scans")?;
        let field_12 = fields.required("workloads")?;
        let rest = fields.rest()?;
        Ok(Self {
            best_risk_tier: field_0,
            critical: field_1,
            exposed_with_critical: field_2,
            fixable: field_3,
            high: field_4,
            images: field_5,
            name: field_6,
            no_policy: field_7,
            organization_id: field_8,
            platform: field_9,
            slug: field_10,
            stale_scans: field_11,
            workloads: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for OrgPosture {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("best_risk_tier", &self.best_risk_tier)?;
        out.put("critical", &self.critical)?;
        out.put("exposed_with_critical", &self.exposed_with_critical)?;
        out.put("fixable", &self.fixable)?;
        out.put("high", &self.high)?;
        out.put("images", &self.images)?;
        crate::models::codec::put_some(out, "name", &self.name)?;
        out.put("no_policy", &self.no_policy)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "platform", &self.platform)?;
        crate::models::codec::put_some(out, "slug", &self.slug)?;
        out.put("stale_scans", &self.stale_scans)?;
        out.put("workloads", &self.workloads)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for OrgPosture {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for OrgPosture {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
