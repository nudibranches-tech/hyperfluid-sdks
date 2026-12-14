// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a final backup stands.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BackupState>))]
public readonly partial record struct BackupState(string Value) : IStringEnum<BackupState>
{
    /// <summary><c>not_started</c></summary>
    public static BackupState NotStarted { get; } = new("not_started");

    /// <summary><c>running</c></summary>
    public static BackupState Running { get; } = new("running");

    /// <summary><c>completed</c></summary>
    public static BackupState Completed { get; } = new("completed");

    /// <summary><c>failed</c></summary>
    public static BackupState Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "not_started" or "running" or "completed" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_started</c></summary>
        public const string NotStarted = "not_started";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>completed</c></summary>
        public const string Completed = "completed";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static BackupState IStringEnum<BackupState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BackupState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
