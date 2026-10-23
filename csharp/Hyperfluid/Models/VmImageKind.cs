// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a VM uses an image.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<VmImageKind>))]
public readonly partial record struct VmImageKind(string Value) : IStringEnum<VmImageKind>
{
    /// <summary><c>disk</c></summary>
    public static VmImageKind Disk { get; } = new("disk");

    /// <summary><c>installer</c></summary>
    public static VmImageKind Installer { get; } = new("installer");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "disk" or "installer";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>disk</c></summary>
        public const string Disk = "disk";

        /// <summary><c>installer</c></summary>
        public const string Installer = "installer";
    }

    static VmImageKind IStringEnum<VmImageKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator VmImageKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
