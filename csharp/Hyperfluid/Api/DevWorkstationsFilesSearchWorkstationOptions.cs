// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="DevWorkstationsFilesApi.SearchWorkstationAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record DevWorkstationsFilesSearchWorkstationOptions
{
    /// <summary>
    /// The text to find: 1 to 256 characters, no line break. A plain string
    /// unless <c>regex</c> is set.
    /// </summary>
    public required string Q { get; init; }

    /// <summary>
    /// Clone directory of the repository to search, as returned by
    /// <c>GET /api/dev/workstations/{id}/repositories</c>. Absent = the primary one.
    /// </summary>
    public string? Repo { get; init; }

    /// <summary>
    /// Read <c>q</c> as an extended regular expression (POSIX ERE). Back-references
    /// (<c>\1</c>-<c>\9</c>) are refused.
    /// </summary>
    public bool? Regex { get; init; }

    /// <summary>
    /// Match the case exactly. Off by default.
    /// </summary>
    public bool? CaseSensitive { get; init; }

    /// <summary>
    /// Match whole words only.
    /// </summary>
    public bool? WholeWord { get; init; }

    /// <summary>
    /// Comma-separated globs a file must match to be searched (at most 8, 128
    /// characters each). A glob without <c>/</c> matches at any depth, one ending in
    /// <c>/</c> the whole folder: <c>*.ts</c>, <c>src/</c>, <c>src/**/*.rs</c>.
    /// </summary>
    public string? Include { get; init; }

    /// <summary>
    /// Comma-separated globs of files to leave out, same rules as <c>include</c>.
    /// </summary>
    public string? Exclude { get; init; }

    /// <summary>
    /// Most matches to return: 500 by default, 2000 at most.
    /// </summary>
    public int? Limit { get; init; }
}
