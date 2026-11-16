// this file is @generated
use super::workstation_file_op::WorkstationFileOp;

/// Audit payload for one IDE file operation on a dev workstation, recorded
/// while the organization is in audit mode (ADR-0058 U-1).
///
/// METADATA ONLY, like [`WorkstationTerminalCommandLog`]: there is no field
/// for file content, a search query or a match line, so no defect in a capture
/// site can put a secret into the record. A search is identified by the
/// sha256 of its query, which lets a reviewer match two searches without
/// reading either.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationFileAccessLog {
    /// Bytes that moved: the file read, the body written or uploaded, the
    /// archive downloaded, the preview text a search returned. 0 when none
    /// moved (a delete, a move).
    pub bytes: i64,

    /// `search` only: how many matches were returned.
    pub matches: Option<i32>,

    pub op: WorkstationFileOp,

    /// Repo-relative path acted on (the source of a move). Absent for a
    /// search, which names no path.
    pub path: Option<String>,

    /// `search` only: sha256 of the query text.
    pub q_sha256: Option<String>,

    /// The clone dir the path is relative to.
    pub repo: String,

    /// See [`WorkstationAgentRequestLog::resource_id`].
    pub resource_id: String,

    /// sha256 of those bytes, when they are known.
    pub sha256: Option<String>,

    /// `move` only: where the entry went.
    pub to_path: Option<String>,

    /// `move` only: the clone dir the entry went to.
    pub to_repo: Option<String>,

    pub workstation_id: uuid::Uuid,

    pub workstation_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationFileAccessLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        bytes: i64,
        op: impl Into<WorkstationFileOp>,
        repo: impl Into<String>,
        resource_id: impl Into<String>,
        workstation_id: uuid::Uuid,
        workstation_name: impl Into<String>,
    ) -> Self {
        Self {
            bytes,
            matches: None,
            op: op.into(),
            path: None,
            q_sha256: None,
            repo: repo.into(),
            resource_id: resource_id.into(),
            sha256: None,
            to_path: None,
            to_repo: None,
            workstation_id,
            workstation_name: workstation_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationFileAccessLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("bytes")?;
        let field_1 = fields.optional("matches")?;
        let field_2 = fields.required("op")?;
        let field_3 = fields.optional("path")?;
        let field_4 = fields.optional("q_sha256")?;
        let field_5 = fields.required("repo")?;
        let field_6 = fields.required("resource_id")?;
        let field_7 = fields.optional("sha256")?;
        let field_8 = fields.optional("to_path")?;
        let field_9 = fields.optional("to_repo")?;
        let field_10 = fields.required("workstation_id")?;
        let field_11 = fields.required("workstation_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            bytes: field_0,
            matches: field_1,
            op: field_2,
            path: field_3,
            q_sha256: field_4,
            repo: field_5,
            resource_id: field_6,
            sha256: field_7,
            to_path: field_8,
            to_repo: field_9,
            workstation_id: field_10,
            workstation_name: field_11,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationFileAccessLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("bytes", &self.bytes)?;
        crate::models::codec::put_some(out, "matches", &self.matches)?;
        out.put("op", &self.op)?;
        crate::models::codec::put_some(out, "path", &self.path)?;
        crate::models::codec::put_some(out, "q_sha256", &self.q_sha256)?;
        out.put("repo", &self.repo)?;
        out.put("resource_id", &self.resource_id)?;
        crate::models::codec::put_some(out, "sha256", &self.sha256)?;
        crate::models::codec::put_some(out, "to_path", &self.to_path)?;
        crate::models::codec::put_some(out, "to_repo", &self.to_repo)?;
        out.put("workstation_id", &self.workstation_id)?;
        out.put("workstation_name", &self.workstation_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationFileAccessLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationFileAccessLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
