// this file is @generated
use serde::{Deserialize, Serialize};

use super::pipeline_run_status::PipelineRunStatus;

#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct PipelineRun {
    pub average_step_duration_millis: i64,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub failures: i64,

    pub files_processed: i64,

    pub files_scanned: i64,

    /// The run still says `Running` but stopped sending heartbeats long enough
    /// ago that the console has given its in-flight references to someone
    /// else.
    ///
    /// Nothing ever flips such a row to a terminal status — a pod killed
    /// outright simply stops beating — so without this a dead run is
    /// indistinguishable from a working one. Computed on read, so it is true
    /// of rows written long before this field existed. Always `false` for a
    /// run that is not `Running`.
    ///
    /// Optional on the wire: a client built from this spec must still be able
    /// to read a console that predates the field, which is the normal state
    /// during a rolling deploy, or whenever someone's CLI is newer than their
    /// cluster. Absent means "no opinion", which reads the same as `false`.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub heartbeat_lost: Option<bool>,

    pub id: uuid::Uuid,

    pub last_heartbeat_at: chrono::DateTime<chrono::Utc>,

    pub organization_id: uuid::Uuid,

    pub pipeline_id: uuid::Uuid,

    /// Name of the pod that executed the run, reported by the executor via the
    /// downward API. Scopes the run's log query to that pod's collected stream
    /// (ADR-0020); `None` falls back to the console-written stream.
    #[serde(skip_serializing_if = "Option::is_none")]
    pub pod_name: Option<String>,

    pub run_duration_millis: i64,

    pub status: PipelineRunStatus,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PipelineRun {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        average_step_duration_millis: i64,
        created_at: chrono::DateTime<chrono::Utc>,
        failures: i64,
        files_processed: i64,
        files_scanned: i64,
        id: uuid::Uuid,
        last_heartbeat_at: chrono::DateTime<chrono::Utc>,
        organization_id: uuid::Uuid,
        pipeline_id: uuid::Uuid,
        run_duration_millis: i64,
        status: PipelineRunStatus,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            average_step_duration_millis,
            created_at,
            failures,
            files_processed,
            files_scanned,
            heartbeat_lost: None,
            id,
            last_heartbeat_at,
            organization_id,
            pipeline_id,
            pod_name: None,
            run_duration_millis,
            status,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}
