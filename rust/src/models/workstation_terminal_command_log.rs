// this file is @generated

/// Audit payload for one command line submitted in a workstation terminal.
///
/// METADATA ONLY, and that is a deliberate contract rather than a limitation
/// to be lifted quietly. There is no field for the command text, so no defect
/// in the capture path can put a password into an audit record. See
/// `domain::workstation_audit::terminal_capture` for why the previous,
/// content-carrying design was withdrawn, and ADR-0045 D2 for the shell-hook
/// mechanism that is the supported route to content.
///
/// What a reviewer gets: who was at a terminal, when, in which session, and at
/// what volume. What they do not get: what was run. Do not describe this event
/// as a command history.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct WorkstationTerminalCommandLog {
    /// Agent CLI the terminal was launched with (`claude`), when it is an
    /// agent terminal rather than a shell.
    pub agent_cli: Option<String>,

    /// The counter met something it does not model (history recall, tab
    /// completion, an unmodelled control sequence), so `visible_len` may not
    /// describe what the shell actually ran.
    pub approximate: bool,

    /// The terminal WebSocket this line arrived on. See [`Self::sequence`].
    pub connection_id: uuid::Uuid,

    /// See [`WorkstationAgentRequestLog::resource_id`].
    pub resource_id: String,

    /// Position of this line within one WebSocket connection, from 1.
    ///
    /// Scoped to `connection_id`, not to the tmux session: a tmux session
    /// outlives its sockets, so a sequence restarting at 1 is a reconnect and
    /// not a gap. Without the pair, a reviewer cannot tell those apart.
    pub sequence: i64,

    /// tmux session the line was typed into; `None` for a plain login shell.
    pub tmux_session: Option<String>,

    /// Characters submitted on the line.
    pub visible_len: i32,

    pub workstation_id: uuid::Uuid,

    pub workstation_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl WorkstationTerminalCommandLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        approximate: bool,
        connection_id: uuid::Uuid,
        resource_id: impl Into<String>,
        sequence: i64,
        visible_len: i32,
        workstation_id: uuid::Uuid,
        workstation_name: impl Into<String>,
    ) -> Self {
        Self {
            agent_cli: None,
            approximate,
            connection_id,
            resource_id: resource_id.into(),
            sequence,
            tmux_session: None,
            visible_len,
            workstation_id,
            workstation_name: workstation_name.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for WorkstationTerminalCommandLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("agent_cli")?;
        let field_1 = fields.required("approximate")?;
        let field_2 = fields.required("connection_id")?;
        let field_3 = fields.required("resource_id")?;
        let field_4 = fields.required("sequence")?;
        let field_5 = fields.optional("tmux_session")?;
        let field_6 = fields.required("visible_len")?;
        let field_7 = fields.required("workstation_id")?;
        let field_8 = fields.required("workstation_name")?;
        let rest = fields.rest()?;
        Ok(Self {
            agent_cli: field_0,
            approximate: field_1,
            connection_id: field_2,
            resource_id: field_3,
            sequence: field_4,
            tmux_session: field_5,
            visible_len: field_6,
            workstation_id: field_7,
            workstation_name: field_8,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for WorkstationTerminalCommandLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "agent_cli", &self.agent_cli)?;
        out.put("approximate", &self.approximate)?;
        out.put("connection_id", &self.connection_id)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("sequence", &self.sequence)?;
        crate::models::codec::put_some(out, "tmux_session", &self.tmux_session)?;
        out.put("visible_len", &self.visible_len)?;
        out.put("workstation_id", &self.workstation_id)?;
        out.put("workstation_name", &self.workstation_name)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for WorkstationTerminalCommandLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for WorkstationTerminalCommandLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
