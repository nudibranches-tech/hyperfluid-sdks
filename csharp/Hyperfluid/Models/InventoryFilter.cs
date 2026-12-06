// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A question put to the inventory. A line answers it or does not.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<InventoryFilter>))]
public readonly partial record struct InventoryFilter(string Value) : IStringEnum<InventoryFilter>
{
    /// <summary><c>direct_outside_groups</c></summary>
    public static InventoryFilter DirectOutsideGroups { get; } = new("direct_outside_groups");

    /// <summary><c>sensitive_holders</c></summary>
    public static InventoryFilter SensitiveHolders { get; } = new("sensitive_holders");

    /// <summary><c>ending_in_7_days</c></summary>
    public static InventoryFilter EndingIn7Days { get; } = new("ending_in_7_days");

    /// <summary><c>changed_without_request</c></summary>
    public static InventoryFilter ChangedWithoutRequest { get; } = new("changed_without_request");

    /// <summary><c>roles_changed_since_request</c></summary>
    public static InventoryFilter RolesChangedSinceRequest { get; } = new("roles_changed_since_request");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "direct_outside_groups"
                or "sensitive_holders"
                or "ending_in_7_days"
                or "changed_without_request"
                or "roles_changed_since_request";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>direct_outside_groups</c></summary>
        public const string DirectOutsideGroups = "direct_outside_groups";

        /// <summary><c>sensitive_holders</c></summary>
        public const string SensitiveHolders = "sensitive_holders";

        /// <summary><c>ending_in_7_days</c></summary>
        public const string EndingIn7Days = "ending_in_7_days";

        /// <summary><c>changed_without_request</c></summary>
        public const string ChangedWithoutRequest = "changed_without_request";

        /// <summary><c>roles_changed_since_request</c></summary>
        public const string RolesChangedSinceRequest = "roles_changed_since_request";
    }

    static InventoryFilter IStringEnum<InventoryFilter>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator InventoryFilter(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
