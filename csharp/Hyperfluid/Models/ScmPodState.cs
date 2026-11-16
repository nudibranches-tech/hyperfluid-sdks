// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the workstation's pod holds.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ScmPodState>))]
public readonly partial record struct ScmPodState(string Value) : IStringEnum<ScmPodState>
{
    /// <summary><c>ok</c></summary>
    public static ScmPodState Ok { get; } = new("ok");

    /// <summary><c>propagating</c></summary>
    public static ScmPodState Propagating { get; } = new("propagating");

    /// <summary><c>stale</c></summary>
    public static ScmPodState Stale { get; } = new("stale");

    /// <summary><c>auth_failed</c></summary>
    public static ScmPodState AuthFailed { get; } = new("auth_failed");

    /// <summary><c>unreachable</c></summary>
    public static ScmPodState Unreachable { get; } = new("unreachable");

    /// <summary><c>no_helper</c></summary>
    public static ScmPodState NoHelper { get; } = new("no_helper");

    /// <summary><c>no_token</c></summary>
    public static ScmPodState NoToken { get; } = new("no_token");

    /// <summary><c>not_running</c></summary>
    public static ScmPodState NotRunning { get; } = new("not_running");

    /// <summary><c>origin_mismatch</c></summary>
    public static ScmPodState OriginMismatch { get; } = new("origin_mismatch");

    /// <summary><c>unknown</c></summary>
    public static ScmPodState Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "ok"
                or "propagating"
                or "stale"
                or "auth_failed"
                or "unreachable"
                or "no_helper"
                or "no_token"
                or "not_running"
                or "origin_mismatch"
                or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ok</c></summary>
        public const string Ok = "ok";

        /// <summary><c>propagating</c></summary>
        public const string Propagating = "propagating";

        /// <summary><c>stale</c></summary>
        public const string Stale = "stale";

        /// <summary><c>auth_failed</c></summary>
        public const string AuthFailed = "auth_failed";

        /// <summary><c>unreachable</c></summary>
        public const string Unreachable = "unreachable";

        /// <summary><c>no_helper</c></summary>
        public const string NoHelper = "no_helper";

        /// <summary><c>no_token</c></summary>
        public const string NoToken = "no_token";

        /// <summary><c>not_running</c></summary>
        public const string NotRunning = "not_running";

        /// <summary><c>origin_mismatch</c></summary>
        public const string OriginMismatch = "origin_mismatch";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static ScmPodState IStringEnum<ScmPodState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ScmPodState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
