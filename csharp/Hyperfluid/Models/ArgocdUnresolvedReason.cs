// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdUnresolvedReason>))]
public readonly partial record struct ArgocdUnresolvedReason(string Value) : IStringEnum<ArgocdUnresolvedReason>
{
    /// <summary><c>not_connected</c></summary>
    public static ArgocdUnresolvedReason NotConnected { get; } = new("not_connected");

    /// <summary><c>not_found</c></summary>
    public static ArgocdUnresolvedReason NotFound { get; } = new("not_found");

    /// <summary><c>outside_environment</c></summary>
    public static ArgocdUnresolvedReason OutsideEnvironment { get; } = new("outside_environment");

    /// <summary><c>unreachable</c></summary>
    public static ArgocdUnresolvedReason Unreachable { get; } = new("unreachable");

    /// <summary><c>token_rejected</c></summary>
    public static ArgocdUnresolvedReason TokenRejected { get; } = new("token_rejected");

    /// <summary><c>busy</c></summary>
    public static ArgocdUnresolvedReason Busy { get; } = new("busy");

    /// <summary><c>timeout</c></summary>
    public static ArgocdUnresolvedReason Timeout { get; } = new("timeout");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "not_connected"
                or "not_found"
                or "outside_environment"
                or "unreachable"
                or "token_rejected"
                or "busy"
                or "timeout";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>not_connected</c></summary>
        public const string NotConnected = "not_connected";

        /// <summary><c>not_found</c></summary>
        public const string NotFound = "not_found";

        /// <summary><c>outside_environment</c></summary>
        public const string OutsideEnvironment = "outside_environment";

        /// <summary><c>unreachable</c></summary>
        public const string Unreachable = "unreachable";

        /// <summary><c>token_rejected</c></summary>
        public const string TokenRejected = "token_rejected";

        /// <summary><c>busy</c></summary>
        public const string Busy = "busy";

        /// <summary><c>timeout</c></summary>
        public const string Timeout = "timeout";
    }

    static ArgocdUnresolvedReason IStringEnum<ArgocdUnresolvedReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdUnresolvedReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
