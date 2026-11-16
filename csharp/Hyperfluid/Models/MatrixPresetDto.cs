// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// <c>tchap</c> (hosts derived from the MXID; decrypted messages stay in the cluster
/// unless <c>allow_external_inference</c>) or <c>generic</c> (any homeserver: <c>homeserver_url</c>
/// and an allowlist are required).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<MatrixPresetDto>))]
public readonly partial record struct MatrixPresetDto(string Value) : IStringEnum<MatrixPresetDto>
{
    /// <summary><c>tchap</c></summary>
    public static MatrixPresetDto Tchap { get; } = new("tchap");

    /// <summary><c>generic</c></summary>
    public static MatrixPresetDto Generic { get; } = new("generic");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "tchap" or "generic";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>tchap</c></summary>
        public const string Tchap = "tchap";

        /// <summary><c>generic</c></summary>
        public const string Generic = "generic";
    }

    static MatrixPresetDto IStringEnum<MatrixPresetDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator MatrixPresetDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
