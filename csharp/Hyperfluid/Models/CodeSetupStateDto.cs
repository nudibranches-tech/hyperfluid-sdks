// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<CodeSetupStateDto>))]
public readonly partial record struct CodeSetupStateDto(string Value) : IStringEnum<CodeSetupStateDto>
{
    /// <summary><c>pending</c></summary>
    public static CodeSetupStateDto Pending { get; } = new("pending");

    /// <summary><c>running</c></summary>
    public static CodeSetupStateDto Running { get; } = new("running");

    /// <summary><c>succeeded</c></summary>
    public static CodeSetupStateDto Succeeded { get; } = new("succeeded");

    /// <summary><c>failed</c></summary>
    public static CodeSetupStateDto Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "pending" or "running" or "succeeded" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>pending</c></summary>
        public const string Pending = "pending";

        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>succeeded</c></summary>
        public const string Succeeded = "succeeded";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static CodeSetupStateDto IStringEnum<CodeSetupStateDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator CodeSetupStateDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
