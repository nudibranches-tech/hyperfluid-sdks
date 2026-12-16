// this file is @generated

/// The desktop block of a virtual machine response (ADR-0078).
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineDesktopResponse {
    pub clipboard: bool,

    pub file_transfer: bool,

    /// The guest account the owner logs into.
    pub guest_username: String,

    /// That condition's reason while it is not `True`; absent when ready or
    /// when the operator has not reported the condition yet.
    pub not_ready_reason: Option<String>,

    /// Whether the owner is still a member of the organization. A desktop whose
    /// owner left is stopped and its password rotated; nobody inherits it.
    pub owner_is_member: bool,

    /// The owner's OIDC `sub`: the only identity a session can be opened for.
    pub owner_user_id: uuid::Uuid,

    /// Whether a session can be opened: the readiness condition of the
    /// transport the desktop runs on is `True` (`BluewarpReady` on a desktop
    /// whose effective transport is Bluewarp, `DesktopReady` otherwise).
    pub ready: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl VirtualMachineDesktopResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        clipboard: bool,
        file_transfer: bool,
        guest_username: impl Into<String>,
        owner_is_member: bool,
        owner_user_id: uuid::Uuid,
        ready: bool,
    ) -> Self {
        Self {
            clipboard,
            file_transfer,
            guest_username: guest_username.into(),
            not_ready_reason: None,
            owner_is_member,
            owner_user_id,
            ready,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for VirtualMachineDesktopResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("clipboard")?;
        let field_1 = fields.required("file_transfer")?;
        let field_2 = fields.required("guest_username")?;
        let field_3 = fields.optional("not_ready_reason")?;
        let field_4 = fields.required("owner_is_member")?;
        let field_5 = fields.required("owner_user_id")?;
        let field_6 = fields.required("ready")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard: field_0,
            file_transfer: field_1,
            guest_username: field_2,
            not_ready_reason: field_3,
            owner_is_member: field_4,
            owner_user_id: field_5,
            ready: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for VirtualMachineDesktopResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("clipboard", &self.clipboard)?;
        out.put("file_transfer", &self.file_transfer)?;
        out.put("guest_username", &self.guest_username)?;
        crate::models::codec::put_some(out, "not_ready_reason", &self.not_ready_reason)?;
        out.put("owner_is_member", &self.owner_is_member)?;
        out.put("owner_user_id", &self.owner_user_id)?;
        out.put("ready", &self.ready)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for VirtualMachineDesktopResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for VirtualMachineDesktopResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
