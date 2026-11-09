// this file is @generated

/// One opencode permission request that is CURRENTLY pending (awaiting a user
/// decision), normalized into the same `{ id, sessionId, action, resources }`
/// shape the frontend already derives from the live `permission.asked` event
/// stream. The list endpoint returns ALL pending requests across ALL sessions
/// of the workstation (parent + `task` sub-agents) so the browser can reconcile
/// prompts it never saw on the socket (reconnect, connection gap) and so a
/// prompt is never lost.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PendingPermission {
    /// The permission being requested (e.g. `bash`, `external_directory`).
    pub action: String,

    /// Opencode permission request id (`per_...`); reply via the existing
    /// `.../permissions/{rid}/reply` route.
    pub id: String,

    /// Human-readable subjects of the request: the request's `patterns` when
    /// present, else the single command / filepath from `metadata`, else empty.
    pub resources: Vec<String>,

    /// Opencode session id (`ses_...`) the request belongs to — parent or a
    /// `task` sub-agent's child session.
    pub session_id: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PendingPermission {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        action: impl Into<String>,
        id: impl Into<String>,
        resources: Vec<String>,
        session_id: impl Into<String>,
    ) -> Self {
        Self {
            action: action.into(),
            id: id.into(),
            resources,
            session_id: session_id.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PendingPermission {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("action")?;
        let field_1 = fields.required("id")?;
        let field_2 = fields.required("resources")?;
        let field_3 = fields.required("session_id")?;
        let rest = fields.rest()?;
        Ok(Self {
            action: field_0,
            id: field_1,
            resources: field_2,
            session_id: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PendingPermission {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("action", &self.action)?;
        out.put("id", &self.id)?;
        out.put("resources", &self.resources)?;
        out.put("session_id", &self.session_id)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PendingPermission {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PendingPermission {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
