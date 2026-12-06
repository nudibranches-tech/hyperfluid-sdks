// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Why a step failed, as far as the model and the UI may know.
/// </summary>
/// <remarks>
/// There is no <c>not_found</c>, <c>out_of_scope</c> or <c>forbidden</c>: they are one code,
/// <c>unavailable</c>, so the agent cannot tell a missing id from a denied one
/// (ADR-0080 H5). The detail stays in the server logs and the audit trail.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ToolErrorCode>))]
public readonly partial record struct ToolErrorCode(string Value) : IStringEnum<ToolErrorCode>
{
    /// <summary><c>unavailable</c></summary>
    public static ToolErrorCode Unavailable { get; } = new("unavailable");

    /// <summary><c>invalid_args</c></summary>
    public static ToolErrorCode InvalidArgs { get; } = new("invalid_args");

    /// <summary><c>backend_busy</c></summary>
    public static ToolErrorCode BackendBusy { get; } = new("backend_busy");

    /// <summary><c>timeout</c></summary>
    public static ToolErrorCode Timeout { get; } = new("timeout");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "unavailable" or "invalid_args" or "backend_busy" or "timeout";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>unavailable</c></summary>
        public const string Unavailable = "unavailable";

        /// <summary><c>invalid_args</c></summary>
        public const string InvalidArgs = "invalid_args";

        /// <summary><c>backend_busy</c></summary>
        public const string BackendBusy = "backend_busy";

        /// <summary><c>timeout</c></summary>
        public const string Timeout = "timeout";
    }

    static ToolErrorCode IStringEnum<ToolErrorCode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ToolErrorCode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
