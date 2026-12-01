// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeSessionPhaseDto>))]
public readonly partial record struct CodeSessionPhaseDto(string Value) : IStringEnum<CodeSessionPhaseDto>
{
    /// <summary><c>pending</c></summary>
    public static CodeSessionPhaseDto Pending { get; } = new("pending");

    /// <summary><c>provisioning</c></summary>
    public static CodeSessionPhaseDto Provisioning { get; } = new("provisioning");

    /// <summary><c>ready</c></summary>
    public static CodeSessionPhaseDto Ready { get; } = new("ready");

    /// <summary><c>suspended</c></summary>
    public static CodeSessionPhaseDto Suspended { get; } = new("suspended");

    /// <summary><c>failed</c></summary>
    public static CodeSessionPhaseDto Failed { get; } = new("failed");

    /// <summary><c>terminating</c></summary>
    public static CodeSessionPhaseDto Terminating { get; } = new("terminating");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "provisioning" or "ready" or "suspended" or "failed" or "terminating";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>provisioning</c></summary>
        public const string Provisioning = "provisioning";

        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";

        /// <summary><c>terminating</c></summary>
        public const string Terminating = "terminating";
    }

    static CodeSessionPhaseDto IStringEnum<CodeSessionPhaseDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeSessionPhaseDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
