// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ArgocdSourceKind>))]
public readonly partial record struct ArgocdSourceKind(string Value) : IStringEnum<ArgocdSourceKind>
{
    /// <summary><c>git</c></summary>
    public static ArgocdSourceKind Git { get; } = new("git");

    /// <summary><c>helm</c></summary>
    public static ArgocdSourceKind Helm { get; } = new("helm");

    /// <summary><c>oci</c></summary>
    public static ArgocdSourceKind Oci { get; } = new("oci");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "git" or "helm" or "oci";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>git</c></summary>
        public const string Git = "git";

        /// <summary><c>helm</c></summary>
        public const string Helm = "helm";

        /// <summary><c>oci</c></summary>
        public const string Oci = "oci";
    }

    static ArgocdSourceKind IStringEnum<ArgocdSourceKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ArgocdSourceKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
