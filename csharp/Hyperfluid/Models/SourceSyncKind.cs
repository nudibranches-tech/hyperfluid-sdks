// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What happened to a Git source. Only events are recorded, never every check.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<SourceSyncKind>))]
public readonly partial record struct SourceSyncKind(string Value) : IStringEnum<SourceSyncKind>
{
    /// <summary><c>applied</c></summary>
    public static SourceSyncKind Applied { get; } = new("applied");

    /// <summary><c>no_change</c></summary>
    public static SourceSyncKind NoChange { get; } = new("no_change");

    /// <summary><c>failed</c></summary>
    public static SourceSyncKind Failed { get; } = new("failed");

    /// <summary><c>recovered</c></summary>
    public static SourceSyncKind Recovered { get; } = new("recovered");

    /// <summary><c>warning</c></summary>
    public static SourceSyncKind Warning { get; } = new("warning");

    /// <summary><c>available</c></summary>
    public static SourceSyncKind Available { get; } = new("available");

    /// <summary><c>attached</c></summary>
    public static SourceSyncKind Attached { get; } = new("attached");

    /// <summary><c>edited</c></summary>
    public static SourceSyncKind Edited { get; } = new("edited");

    /// <summary><c>detached</c></summary>
    public static SourceSyncKind Detached { get; } = new("detached");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "applied"
                or "no_change"
                or "failed"
                or "recovered"
                or "warning"
                or "available"
                or "attached"
                or "edited"
                or "detached";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>applied</c></summary>
        public const string Applied = "applied";

        /// <summary><c>no_change</c></summary>
        public const string NoChange = "no_change";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>recovered</c></summary>
        public const string Recovered = "recovered";

        /// <summary><c>warning</c></summary>
        public const string Warning = "warning";

        /// <summary><c>available</c></summary>
        public const string Available = "available";

        /// <summary><c>attached</c></summary>
        public const string Attached = "attached";

        /// <summary><c>edited</c></summary>
        public const string Edited = "edited";

        /// <summary><c>detached</c></summary>
        public const string Detached = "detached";
    }

    static SourceSyncKind IStringEnum<SourceSyncKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator SourceSyncKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
