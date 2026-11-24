// this file is @generated
use super::{
    volume_backup_coverage_state::VolumeBackupCoverageState,
    volume_backup_location_kind::VolumeBackupLocationKind,
    volume_backup_source_kind::VolumeBackupSourceKind,
    volume_backup_uncovered_reason::VolumeBackupUncoveredReason,
};

/// Backup state of one volume.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VolumeBackupCoverageResponse {
    /// The backup target's name while the points go to the one the app or workstation picked.
    pub backup_target: Option<String>,

    pub claim_name: String,

    /// Scheduled runs that failed in a row.
    pub consecutive_failures: i32,

    pub coverage: Option<VolumeBackupCoverageState>,

    /// A point of this volume is being taken.
    pub in_flight: bool,

    pub last_success_at: Option<chrono::DateTime<chrono::Utc>>,

    pub location_kind: Option<VolumeBackupLocationKind>,

    pub next_run_at: Option<chrono::DateTime<chrono::Utc>>,

    /// Completed points of this volume name, deleted ones of earlier volumes included.
    pub point_count: i32,

    pub source_kind: VolumeBackupSourceKind,

    pub source_name: String,

    pub uncovered_reason: Option<VolumeBackupUncoveredReason>,

    /// A workstation's volume: only its owner sees it.
    pub workspace: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VolumeBackupCoverageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        claim_name: impl Into<String>,
        consecutive_failures: i32,
        in_flight: bool,
        point_count: i32,
        source_kind: impl Into<VolumeBackupSourceKind>,
        source_name: impl Into<String>,
        workspace: bool,
    ) -> Self {
        Self {
            backup_target: None,
            claim_name: claim_name.into(),
            consecutive_failures,
            coverage: None,
            in_flight,
            last_success_at: None,
            location_kind: None,
            next_run_at: None,
            point_count,
            source_kind: source_kind.into(),
            source_name: source_name.into(),
            uncovered_reason: None,
            workspace,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VolumeBackupCoverageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("backup_target")?;
        let field_1 = fields.required("claim_name")?;
        let field_2 = fields.required("consecutive_failures")?;
        let field_3 = fields.optional("coverage")?;
        let field_4 = fields.required("in_flight")?;
        let field_5 = fields.optional("last_success_at")?;
        let field_6 = fields.optional("location_kind")?;
        let field_7 = fields.optional("next_run_at")?;
        let field_8 = fields.required("point_count")?;
        let field_9 = fields.required("source_kind")?;
        let field_10 = fields.required("source_name")?;
        let field_11 = fields.optional("uncovered_reason")?;
        let field_12 = fields.required("workspace")?;
        let rest = fields.rest()?;
        Ok(Self {
            backup_target: field_0,
            claim_name: field_1,
            consecutive_failures: field_2,
            coverage: field_3,
            in_flight: field_4,
            last_success_at: field_5,
            location_kind: field_6,
            next_run_at: field_7,
            point_count: field_8,
            source_kind: field_9,
            source_name: field_10,
            uncovered_reason: field_11,
            workspace: field_12,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VolumeBackupCoverageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "backup_target", &self.backup_target)?;
        out.put("claim_name", &self.claim_name)?;
        out.put("consecutive_failures", &self.consecutive_failures)?;
        crate::models::codec::put_some(out, "coverage", &self.coverage)?;
        out.put("in_flight", &self.in_flight)?;
        crate::models::codec::put_some(out, "last_success_at", &self.last_success_at)?;
        crate::models::codec::put_some(out, "location_kind", &self.location_kind)?;
        crate::models::codec::put_some(out, "next_run_at", &self.next_run_at)?;
        out.put("point_count", &self.point_count)?;
        out.put("source_kind", &self.source_kind)?;
        out.put("source_name", &self.source_name)?;
        crate::models::codec::put_some(out, "uncovered_reason", &self.uncovered_reason)?;
        out.put("workspace", &self.workspace)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VolumeBackupCoverageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VolumeBackupCoverageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
