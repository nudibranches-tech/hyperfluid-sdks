// this file is @generated
use super::{
    sftp_exposure_setting::SftpExposureSetting, sftp_zone_exposure_change::SftpZoneExposureChange,
};

/// Audit payload for an organization admin's SFTP exposure change. Recorded
/// once per request that moves at least one zone, before any zone is written;
/// a request that moves none records nothing.
///
/// Zones can disagree before the change (one written by an earlier request,
/// another not reached by the feature sync yet), so the previous exposure is
/// recorded per zone rather than as one value. Zones already at the requested
/// exposure are left out: they did not change.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SftpExposureChangedLog {
    /// The caller's validated Keycloak subject, the same value as the
    /// entry's `oauth_id`.
    pub actor: uuid::Uuid,

    pub exposure: SftpExposureSetting,

    pub organization_id: uuid::Uuid,

    /// The zones the change moves, primary zone first.
    pub zones: Vec<SftpZoneExposureChange>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SftpExposureChangedLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        actor: uuid::Uuid,
        exposure: impl Into<SftpExposureSetting>,
        organization_id: uuid::Uuid,
        zones: Vec<SftpZoneExposureChange>,
    ) -> Self {
        Self {
            actor,
            exposure: exposure.into(),
            organization_id,
            zones,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SftpExposureChangedLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("actor")?;
        let field_1 = fields.required("exposure")?;
        let field_2 = fields.required("organization_id")?;
        let field_3 = fields.required("zones")?;
        let rest = fields.rest()?;
        Ok(Self {
            actor: field_0,
            exposure: field_1,
            organization_id: field_2,
            zones: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SftpExposureChangedLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("actor", &self.actor)?;
        out.put("exposure", &self.exposure)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("zones", &self.zones)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SftpExposureChangedLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SftpExposureChangedLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
