// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What approving would do to one grant slot of the requester.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PlannedEffect>))]
public readonly partial record struct PlannedEffect(string Value) : IStringEnum<PlannedEffect>
{
    /// <summary><c>new_grant</c></summary>
    public static PlannedEffect NewGrant { get; } = new("new_grant");

    /// <summary><c>extends_grant</c></summary>
    public static PlannedEffect ExtendsGrant { get; } = new("extends_grant");

    /// <summary><c>makes_permanent</c></summary>
    public static PlannedEffect MakesPermanent { get; } = new("makes_permanent");

    /// <summary><c>already_held</c></summary>
    public static PlannedEffect AlreadyHeld { get; } = new("already_held");

    /// <summary><c>new_role_binding</c></summary>
    public static PlannedEffect NewRoleBinding { get; } = new("new_role_binding");

    /// <summary><c>extends_role_binding</c></summary>
    public static PlannedEffect ExtendsRoleBinding { get; } = new("extends_role_binding");

    /// <summary><c>org_wide_role</c></summary>
    public static PlannedEffect OrgWideRole { get; } = new("org_wide_role");

    /// <summary><c>extends_wider_grant</c></summary>
    public static PlannedEffect ExtendsWiderGrant { get; } = new("extends_wider_grant");

    /// <summary><c>slot_held_wider</c></summary>
    public static PlannedEffect SlotHeldWider { get; } = new("slot_held_wider");

    /// <summary><c>role_change</c></summary>
    public static PlannedEffect RoleChange { get; } = new("role_change");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "new_grant"
                or "extends_grant"
                or "makes_permanent"
                or "already_held"
                or "new_role_binding"
                or "extends_role_binding"
                or "org_wide_role"
                or "extends_wider_grant"
                or "slot_held_wider"
                or "role_change";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>new_grant</c></summary>
        public const string NewGrant = "new_grant";

        /// <summary><c>extends_grant</c></summary>
        public const string ExtendsGrant = "extends_grant";

        /// <summary><c>makes_permanent</c></summary>
        public const string MakesPermanent = "makes_permanent";

        /// <summary><c>already_held</c></summary>
        public const string AlreadyHeld = "already_held";

        /// <summary><c>new_role_binding</c></summary>
        public const string NewRoleBinding = "new_role_binding";

        /// <summary><c>extends_role_binding</c></summary>
        public const string ExtendsRoleBinding = "extends_role_binding";

        /// <summary><c>org_wide_role</c></summary>
        public const string OrgWideRole = "org_wide_role";

        /// <summary><c>extends_wider_grant</c></summary>
        public const string ExtendsWiderGrant = "extends_wider_grant";

        /// <summary><c>slot_held_wider</c></summary>
        public const string SlotHeldWider = "slot_held_wider";

        /// <summary><c>role_change</c></summary>
        public const string RoleChange = "role_change";
    }

    static PlannedEffect IStringEnum<PlannedEffect>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PlannedEffect(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
