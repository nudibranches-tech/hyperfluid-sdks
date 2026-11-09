// this file is @generated

/// The last sync of IAM grants onto the environment's Keycloak roles. The
/// operator re-runs it on every reconcile (at least every 5 minutes), so a
/// grant change reaches Airflow within that delay.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct AirflowUiPermissionsResponse {
    /// Revision of the grants now applied in Keycloak — equal to the
    /// `revision` of the internal `ui-permissions` read at that time.
    pub applied_revision: Option<String>,

    /// Why the last sync failed; absent when it succeeded.
    pub error: Option<String>,

    /// When the last successful sync ran (RFC 3339).
    pub synced_at: Option<String>,

    /// Principals granted in IAM with no account in the organization's realm
    /// yet (they have never signed in); they get their access on a later sync.
    pub unresolved_principals: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl AirflowUiPermissionsResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(unresolved_principals: i32) -> Self {
        Self {
            applied_revision: None,
            error: None,
            synced_at: None,
            unresolved_principals,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for AirflowUiPermissionsResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("applied_revision")?;
        let field_1 = fields.optional("error")?;
        let field_2 = fields.optional("synced_at")?;
        let field_3 = fields.required("unresolved_principals")?;
        let rest = fields.rest()?;
        Ok(Self {
            applied_revision: field_0,
            error: field_1,
            synced_at: field_2,
            unresolved_principals: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for AirflowUiPermissionsResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "applied_revision", &self.applied_revision)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "synced_at", &self.synced_at)?;
        out.put("unresolved_principals", &self.unresolved_principals)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for AirflowUiPermissionsResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for AirflowUiPermissionsResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
