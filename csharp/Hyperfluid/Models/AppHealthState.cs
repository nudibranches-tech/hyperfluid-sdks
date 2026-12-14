// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the version in use runs.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AppHealthState>))]
public readonly partial record struct AppHealthState(string Value) : IStringEnum<AppHealthState>
{
    /// <summary><c>ok</c></summary>
    public static AppHealthState Ok { get; } = new("ok");

    /// <summary><c>down</c></summary>
    public static AppHealthState Down { get; } = new("down");

    /// <summary><c>unknown</c></summary>
    public static AppHealthState Unknown { get; } = new("unknown");

    /// <summary><c>not_running</c></summary>
    public static AppHealthState NotRunning { get; } = new("not_running");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ok" or "down" or "unknown" or "not_running";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ok</c></summary>
        public const string Ok = "ok";

        /// <summary><c>down</c></summary>
        public const string Down = "down";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";

        /// <summary><c>not_running</c></summary>
        public const string NotRunning = "not_running";
    }

    static AppHealthState IStringEnum<AppHealthState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AppHealthState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
