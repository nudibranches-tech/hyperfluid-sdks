// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BackendDriver>))]
public readonly partial record struct BackendDriver(string Value) : IStringEnum<BackendDriver>
{
    /// <summary><c>cephRgw</c></summary>
    public static BackendDriver CephRgw { get; } = new("cephRgw");

    /// <summary><c>s3</c></summary>
    public static BackendDriver S3 { get; } = new("s3");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "cephRgw" or "s3";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>cephRgw</c></summary>
        public const string CephRgw = "cephRgw";

        /// <summary><c>s3</c></summary>
        public const string S3 = "s3";
    }

    static BackendDriver IStringEnum<BackendDriver>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BackendDriver(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
