// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PreviewState>))]
public readonly partial record struct PreviewState(string Value) : IStringEnum<PreviewState>
{
    /// <summary><c>deploying</c></summary>
    public static PreviewState Deploying { get; } = new("deploying");

    /// <summary><c>ready</c></summary>
    public static PreviewState Ready { get; } = new("ready");

    /// <summary><c>failed</c></summary>
    public static PreviewState Failed { get; } = new("failed");

    /// <summary><c>stopped</c></summary>
    public static PreviewState Stopped { get; } = new("stopped");

    /// <summary><c>removed</c></summary>
    public static PreviewState Removed { get; } = new("removed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "deploying" or "ready" or "failed" or "stopped" or "removed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>deploying</c></summary>
        public const string Deploying = "deploying";

        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";

        /// <summary><c>removed</c></summary>
        public const string Removed = "removed";
    }

    static PreviewState IStringEnum<PreviewState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PreviewState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
