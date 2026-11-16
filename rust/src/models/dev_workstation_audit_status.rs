// this file is @generated
use super::preview_posture::PreviewPosture;

/// What this workstation's user is told. Carries no transcript content: a
/// notice is not a read of the record.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DevWorkstationAuditStatus {
    /// Requests sent to the agent are recorded.
    pub agent_requests_recorded: bool,

    /// The IDE's file operations (read, write, upload, download, move, delete,
    /// search) are recorded as metadata: who touched which path, how many
    /// bytes, never the content.
    pub file_access_recorded: bool,

    pub preview_posture: PreviewPosture,

    /// Is anything at all being recorded on this workstation?
    pub recording: bool,

    /// Days a record is kept. `None` when nothing is being recorded.
    pub retention_days: Option<i32>,

    /// Command lines submitted in a terminal are recorded.
    pub terminal_commands_recorded: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DevWorkstationAuditStatus {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        agent_requests_recorded: bool,
        file_access_recorded: bool,
        preview_posture: impl Into<PreviewPosture>,
        recording: bool,
        terminal_commands_recorded: bool,
    ) -> Self {
        Self {
            agent_requests_recorded,
            file_access_recorded,
            preview_posture: preview_posture.into(),
            recording,
            retention_days: None,
            terminal_commands_recorded,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DevWorkstationAuditStatus {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("agent_requests_recorded")?;
        let field_1 = fields.required("file_access_recorded")?;
        let field_2 = fields.required("preview_posture")?;
        let field_3 = fields.required("recording")?;
        let field_4 = fields.optional("retention_days")?;
        let field_5 = fields.required("terminal_commands_recorded")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent_requests_recorded: field_0,
            file_access_recorded: field_1,
            preview_posture: field_2,
            recording: field_3,
            retention_days: field_4,
            terminal_commands_recorded: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DevWorkstationAuditStatus {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("agent_requests_recorded", &self.agent_requests_recorded)?;
        out.put("file_access_recorded", &self.file_access_recorded)?;
        out.put("preview_posture", &self.preview_posture)?;
        out.put("recording", &self.recording)?;
        crate::models::codec::put_some(out, "retention_days", &self.retention_days)?;
        out.put(
            "terminal_commands_recorded",
            &self.terminal_commands_recorded,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DevWorkstationAuditStatus {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DevWorkstationAuditStatus {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
