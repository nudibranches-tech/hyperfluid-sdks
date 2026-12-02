// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdSyncStatus>))]
public readonly partial record struct ArgocdSyncStatus(string Value) : IStringEnum<ArgocdSyncStatus>
{
    /// <summary><c>synced</c></summary>
    public static ArgocdSyncStatus Synced { get; } = new("synced");

    /// <summary><c>out_of_sync</c></summary>
    public static ArgocdSyncStatus OutOfSync { get; } = new("out_of_sync");

    /// <summary><c>unknown</c></summary>
    public static ArgocdSyncStatus Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "synced" or "out_of_sync" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>synced</c></summary>
        public const string Synced = "synced";

        /// <summary><c>out_of_sync</c></summary>
        public const string OutOfSync = "out_of_sync";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static ArgocdSyncStatus IStringEnum<ArgocdSyncStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdSyncStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
