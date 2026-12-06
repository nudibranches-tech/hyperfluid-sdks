// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RunStatus>))]
public readonly partial record struct RunStatus(string Value) : IStringEnum<RunStatus>
{
    /// <summary><c>running</c></summary>
    public static RunStatus Running { get; } = new("running");

    /// <summary><c>waiting_for_session</c></summary>
    public static RunStatus WaitingForSession { get; } = new("waiting_for_session");

    /// <summary><c>paused</c></summary>
    public static RunStatus Paused { get; } = new("paused");

    /// <summary><c>finished</c></summary>
    public static RunStatus Finished { get; } = new("finished");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "running" or "waiting_for_session" or "paused" or "finished";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>waiting_for_session</c></summary>
        public const string WaitingForSession = "waiting_for_session";

        /// <summary><c>paused</c></summary>
        public const string Paused = "paused";

        /// <summary><c>finished</c></summary>
        public const string Finished = "finished";
    }

    static RunStatus IStringEnum<RunStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RunStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
