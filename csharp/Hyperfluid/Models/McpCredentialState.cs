// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a credential stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpCredentialState>))]
public readonly partial record struct McpCredentialState(string Value) : IStringEnum<McpCredentialState>
{
    /// <summary><c>not_needed</c></summary>
    public static McpCredentialState NotNeeded { get; } = new("not_needed");

    /// <summary><c>missing</c></summary>
    public static McpCredentialState Missing { get; } = new("missing");

    /// <summary><c>pending</c></summary>
    public static McpCredentialState Pending { get; } = new("pending");

    /// <summary><c>ready</c></summary>
    public static McpCredentialState Ready { get; } = new("ready");

    /// <summary><c>address_changed</c></summary>
    public static McpCredentialState AddressChanged { get; } = new("address_changed");

    /// <summary><c>invalid</c></summary>
    public static McpCredentialState Invalid { get; } = new("invalid");

    /// <summary><c>store_unavailable</c></summary>
    public static McpCredentialState StoreUnavailable { get; } = new("store_unavailable");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "not_needed"
                or "missing"
                or "pending"
                or "ready"
                or "address_changed"
                or "invalid"
                or "store_unavailable";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_needed</c></summary>
        public const string NotNeeded = "not_needed";

        /// <summary><c>missing</c></summary>
        public const string Missing = "missing";

        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>address_changed</c></summary>
        public const string AddressChanged = "address_changed";

        /// <summary><c>invalid</c></summary>
        public const string Invalid = "invalid";

        /// <summary><c>store_unavailable</c></summary>
        public const string StoreUnavailable = "store_unavailable";
    }

    static McpCredentialState IStringEnum<McpCredentialState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpCredentialState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
