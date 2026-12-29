// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a member did to a tool server of their organization.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<McpServerAction>))]
public readonly partial record struct McpServerAction(string Value) : IStringEnum<McpServerAction>
{
    /// <summary><c>enabled</c></summary>
    public static McpServerAction Enabled { get; } = new("enabled");

    /// <summary><c>updated</c></summary>
    public static McpServerAction Updated { get; } = new("updated");

    /// <summary><c>suspended</c></summary>
    public static McpServerAction Suspended { get; } = new("suspended");

    /// <summary><c>resumed</c></summary>
    public static McpServerAction Resumed { get; } = new("resumed");

    /// <summary><c>removed</c></summary>
    public static McpServerAction Removed { get; } = new("removed");

    /// <summary><c>credential_set</c></summary>
    public static McpServerAction CredentialSet { get; } = new("credential_set");

    /// <summary><c>credential_removed</c></summary>
    public static McpServerAction CredentialRemoved { get; } = new("credential_removed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "enabled"
                or "updated"
                or "suspended"
                or "resumed"
                or "removed"
                or "credential_set"
                or "credential_removed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>enabled</c></summary>
        public const string Enabled = "enabled";

        /// <summary><c>updated</c></summary>
        public const string Updated = "updated";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>resumed</c></summary>
        public const string Resumed = "resumed";

        /// <summary><c>removed</c></summary>
        public const string Removed = "removed";

        /// <summary><c>credential_set</c></summary>
        public const string CredentialSet = "credential_set";

        /// <summary><c>credential_removed</c></summary>
        public const string CredentialRemoved = "credential_removed";
    }

    static McpServerAction IStringEnum<McpServerAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator McpServerAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
