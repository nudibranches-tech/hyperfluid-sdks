// this file is @generated

/// The desktop block of a virtual machine response.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct VirtualMachineDesktopResponse {
    /// The desktop was created asking for the clipboard. It does not say what a
    /// session gets: the organization's channel rule decides, and
    /// `clipboard_opted_out` turns it off on this desktop.
    pub clipboard: bool,

    /// The clipboard is off on this desktop for good, whatever its
    /// organization allows. `false`: the desktop follows its
    /// organization's channel rule.
    pub clipboard_opted_out: Option<bool>,

    /// The same for file transfer; see `file_transfer_opted_out`.
    pub file_transfer: bool,

    /// File transfer and the shared folder are off on this desktop for good,
    /// whatever its organization allows. `false`: the desktop
    /// follows its organization's channel rule.
    pub file_transfer_opted_out: Option<bool>,

    /// The guest account the owner logs into.
    pub guest_username: String,

    /// That condition's reason while it is not `True`; absent when ready or
    /// when the platform has not reported the condition yet.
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
            clipboard_opted_out: None,
            file_transfer,
            file_transfer_opted_out: None,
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
        let field_1 = fields.optional("clipboard_opted_out")?;
        let field_2 = fields.required("file_transfer")?;
        let field_3 = fields.optional("file_transfer_opted_out")?;
        let field_4 = fields.required("guest_username")?;
        let field_5 = fields.optional("not_ready_reason")?;
        let field_6 = fields.required("owner_is_member")?;
        let field_7 = fields.required("owner_user_id")?;
        let field_8 = fields.required("ready")?;
        let rest = fields.rest()?;
        Ok(Self {
            clipboard: field_0,
            clipboard_opted_out: field_1,
            file_transfer: field_2,
            file_transfer_opted_out: field_3,
            guest_username: field_4,
            not_ready_reason: field_5,
            owner_is_member: field_6,
            owner_user_id: field_7,
            ready: field_8,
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
        crate::models::codec::put_some(out, "clipboard_opted_out", &self.clipboard_opted_out)?;
        out.put("file_transfer", &self.file_transfer)?;
        crate::models::codec::put_some(
            out,
            "file_transfer_opted_out",
            &self.file_transfer_opted_out,
        )?;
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
