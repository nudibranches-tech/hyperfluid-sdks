// this file is @generated
use super::condition_view::ConditionView;

#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct HarborStorageBindingView {
    /// Full set of `.status.conditions` from the HarborStorageBinding CRD,
    /// surfaced to the UI so operators can see per-subsystem state
    /// (OrgStorageReady, TenantEnsured, OwnerUserEnsured, StsRoleReady,
    /// OwnerIamCapsRevoked).
    pub conditions: Option<Vec<ConditionView>>,

    pub harbor_slug: String,

    pub last_message: Option<String>,

    pub last_transition_time: Option<chrono::DateTime<chrono::Utc>>,

    pub name: String,

    pub namespace: String,

    pub owner_credentials_secret_ref: Option<String>,

    pub owner_user_ensured: bool,

    pub quota_gb: i32,

    pub ready: bool,

    pub rgw_user: Option<String>,

    /// ARN of the per-Harbor STS IAM role registered in RGW. The console
    /// uses this to call `AssumeRoleWithWebIdentity` on behalf of users;
    /// surfacing it makes "is STS ready?" trivially diagnosable from the UI.
    pub sts_role_arn: Option<String>,

    pub tenant: String,

    pub tenant_ensured: bool,

    /// Storage zone this tenant lives in (`"default"` for the primary).
    pub zone_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl HarborStorageBindingView {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        harbor_slug: impl Into<String>,
        name: impl Into<String>,
        namespace: impl Into<String>,
        owner_user_ensured: bool,
        quota_gb: i32,
        ready: bool,
        tenant: impl Into<String>,
        tenant_ensured: bool,
        zone_id: impl Into<String>,
    ) -> Self {
        Self {
            conditions: None,
            harbor_slug: harbor_slug.into(),
            last_message: None,
            last_transition_time: None,
            name: name.into(),
            namespace: namespace.into(),
            owner_credentials_secret_ref: None,
            owner_user_ensured,
            quota_gb,
            ready,
            rgw_user: None,
            sts_role_arn: None,
            tenant: tenant.into(),
            tenant_ensured,
            zone_id: zone_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for HarborStorageBindingView {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("conditions")?;
        let field_1 = fields.required("harbor_slug")?;
        let field_2 = fields.optional("last_message")?;
        let field_3 = fields.optional("last_transition_time")?;
        let field_4 = fields.required("name")?;
        let field_5 = fields.required("namespace")?;
        let field_6 = fields.optional("owner_credentials_secret_ref")?;
        let field_7 = fields.required("owner_user_ensured")?;
        let field_8 = fields.required("quota_gb")?;
        let field_9 = fields.required("ready")?;
        let field_10 = fields.optional("rgw_user")?;
        let field_11 = fields.optional("sts_role_arn")?;
        let field_12 = fields.required("tenant")?;
        let field_13 = fields.required("tenant_ensured")?;
        let field_14 = fields.required("zone_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            conditions: field_0,
            harbor_slug: field_1,
            last_message: field_2,
            last_transition_time: field_3,
            name: field_4,
            namespace: field_5,
            owner_credentials_secret_ref: field_6,
            owner_user_ensured: field_7,
            quota_gb: field_8,
            ready: field_9,
            rgw_user: field_10,
            sts_role_arn: field_11,
            tenant: field_12,
            tenant_ensured: field_13,
            zone_id: field_14,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for HarborStorageBindingView {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "conditions", &self.conditions)?;
        out.put("harbor_slug", &self.harbor_slug)?;
        crate::models::codec::put_some(out, "last_message", &self.last_message)?;
        crate::models::codec::put_some(out, "last_transition_time", &self.last_transition_time)?;
        out.put("name", &self.name)?;
        out.put("namespace", &self.namespace)?;
        crate::models::codec::put_some(
            out,
            "owner_credentials_secret_ref",
            &self.owner_credentials_secret_ref,
        )?;
        out.put("owner_user_ensured", &self.owner_user_ensured)?;
        out.put("quota_gb", &self.quota_gb)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::put_some(out, "rgw_user", &self.rgw_user)?;
        crate::models::codec::put_some(out, "sts_role_arn", &self.sts_role_arn)?;
        out.put("tenant", &self.tenant)?;
        out.put("tenant_ensured", &self.tenant_ensured)?;
        out.put("zone_id", &self.zone_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for HarborStorageBindingView {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for HarborStorageBindingView {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
