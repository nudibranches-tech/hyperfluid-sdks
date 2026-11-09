// this file is @generated
use super::console_session_phase::ConsoleSessionPhase;

/// Audit payload for a browser console session on a virtual machine. The
/// actor is the enclosing request's `oauth_id`.
///
/// The console carries keyboard-and-screen control of the guest, so the ledger
/// records who attached to which VM and for how long; the bytes relayed are
/// never captured.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineConsoleSessionLog {
    /// `graphical` or `serial`.
    pub console_kind: String,

    /// Seconds the session stayed open. Absent on `opened`.
    pub duration_seconds: Option<i64>,

    /// Why a `closed` session ended: `browser`, `guest`, `token_expired`,
    /// `access_revoked` or `error`. Absent on `opened`.
    pub end_reason: Option<String>,

    pub phase: ConsoleSessionPhase,

    /// `<harbor_slug>/<virtual_machine_id>`, the VM's HRN path, named
    /// `resource_id` so the audit-log API's existing
    /// `event->'data'->>'resource_id'` filter reaches this event.
    pub resource_id: String,

    pub virtual_machine_id: uuid::Uuid,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineConsoleSessionLog {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        console_kind: impl Into<String>,
        phase: impl Into<ConsoleSessionPhase>,
        resource_id: impl Into<String>,
        virtual_machine_id: uuid::Uuid,
    ) -> Self {
        Self {
            console_kind: console_kind.into(),
            duration_seconds: None,
            end_reason: None,
            phase: phase.into(),
            resource_id: resource_id.into(),
            virtual_machine_id,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineConsoleSessionLog {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("console_kind")?;
        let field_1 = fields.optional("duration_seconds")?;
        let field_2 = fields.optional("end_reason")?;
        let field_3 = fields.required("phase")?;
        let field_4 = fields.required("resource_id")?;
        let field_5 = fields.required("virtual_machine_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            console_kind: field_0,
            duration_seconds: field_1,
            end_reason: field_2,
            phase: field_3,
            resource_id: field_4,
            virtual_machine_id: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineConsoleSessionLog {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("console_kind", &self.console_kind)?;
        crate::models::codec::put_some(out, "duration_seconds", &self.duration_seconds)?;
        crate::models::codec::put_some(out, "end_reason", &self.end_reason)?;
        out.put("phase", &self.phase)?;
        out.put("resource_id", &self.resource_id)?;
        out.put("virtual_machine_id", &self.virtual_machine_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineConsoleSessionLog {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineConsoleSessionLog {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
