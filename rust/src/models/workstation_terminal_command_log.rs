// this file is @generated
use serde::{Deserialize, Serialize};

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
#[derive(Clone, Debug, PartialEq, Deserialize, Serialize)]
#[non_exhaustive]
pub struct WorkstationTerminalCommandLog {
    /// Agent CLI the terminal was launched with (`claude`), when it is an
    /// agent terminal rather than a shell.
    #[serde(skip_serializing_if = "Option::is_none")]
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
    #[serde(skip_serializing_if = "Option::is_none")]
    pub tmux_session: Option<String>,

    /// Characters submitted on the line.
    pub visible_len: i32,

    pub workstation_id: uuid::Uuid,

    pub workstation_name: String,

    /// Properties this version of the SDK does not know, sent back as received.
    #[serde(flatten)]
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
