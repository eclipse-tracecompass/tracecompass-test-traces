/*******************************************************************************
 * Copyright (c) 2024, 2026 Ericsson, Efficios Inc and others
 *
 * All rights reserved. This program and the accompanying materials are
 * made available under the terms of the Eclipse Public License 2.0 which
 * accompanies this distribution, and is available at
 * https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *******************************************************************************/

package org.eclipse.tracecompass.testtraces.ctf;

import java.net.URL;

/**
 * Here is the list of the available CTF 2 test traces for the CTF parser.
 */
public enum Ctf2TestTrace {

    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-vl-ints.streams
     * 
     * Please note that this is a data test trace, therefore it does not contain non-data features 
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 4.82 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_VL_INTS("/CTF2-vl-ints", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-vl-ints.streams
     * 
     * Please note that this is a data test trace, therefore it does not contain non-data features 
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 5.5 MB
     * Tracer: LTTng-2.15
     * Event count: 164965
     * Trace length: ~.1s
     * </pre>
     */
    CTF2_kernel("/CTF2-lttng-2.15/kernel", 164965, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-vl-ints.streams
     * 
     * Please note that this is a data test trace, therefore it does not contain non-data features 
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 227 kB
     * Tracer: LTTng 2.15
     * Event count: 122
     * Trace length: ~.1s
     * </pre>
     */
    CTF2_UST("/CTF2-lttng-2.15/ust", 122, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-all-basic-features-be-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 6.14 kB
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_ALL_BASIC_FEATURES_BE_FROM_CTF_1("/CTF2-all-basic-features-be-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-all-basic-features-le-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 6.2 kB
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_ALL_BASIC_FEATURES_LE_FROM_CTF_1("/CTF2-all-basic-features-le-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-clk-vals-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 2.33 kB
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_CLK_VALS_FROM_CTF_1("/CTF2-clk-vals-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-complex-sl-arrays-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.47 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_COMPLEX_SL_ARRAYS_FROM_CTF_1("/CTF2-complex-sl-arrays-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-diff-magic-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 305 B
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_DIFF_MAGIC_FROM_CTF_1("/CTF2-diff-magic-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-dl-array-empty-structs-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 529 B
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_DL_ARRAY_EMPTY_STRUCTS_FROM_CTF_1("/CTF2-dl-array-empty-structs-from-ctf-1", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-dl-array-multi-len-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.49 kB
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_DL_ARRAY_MULTI_LEN_FROM_CTF_1("/CTF2-dl-array-multi-len-from-ctf-1", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-dl-arrays-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 2.24 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_DL_ARRAYS_FROM_CTF_1("/CTF2-dl-arrays-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-dl-blob.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.46 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_DL_BLOB("/CTF2-dl-blob", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-dl-strs-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.1 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_DL_STRS_FROM_CTF_1("/CTF2-dl-strs-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-dst-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 813 B
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_DST_FROM_CTF_1("/CTF2-dst-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-dt-aliases.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 2.16 kB
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_DT_ALIASES("/CTF2-dt-aliases", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-empty-data-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 273 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_EMPTY_DATA_FROM_CTF_1("/CTF2-empty-data-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-er-header-id-nt-str-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 288 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_ER_HEADER_ID_NT_STR_FROM_CTF_1("/CTF2-er-header-id-nt-str-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-fl-bit-map.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 396 B
     * Tracer: hand-generated
     * Event count: 4
     * Trace length: 0
     * </pre>
     */
    CTF2_FL_BIT_MAP("/CTF2-fl-bit-map", 4, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-fl-bit-map-rev.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 426 B
     * Tracer: hand-generated
     * Event count: 4
     * Trace length: 0
     * </pre>
     */
    CTF2_FL_BIT_MAP_REV("/CTF2-fl-bit-map-rev", 4, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-fl-floats-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 2.48 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_FL_FLOATS_FROM_CTF_1("/CTF2-fl-floats-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-fl-sint-64-le-rev.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 532 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_FL_SINT_64_LE_REV("/CTF2-fl-sint-64-le-rev", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-fl-sint-8-le-rev.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 518 B
     * Tracer: hand-generated
     * Event count: 3
     * Trace length: 0
     * </pre>
     */
    CTF2_FL_SINT_8_LE_REV("/CTF2-fl-sint-8-le-rev", 3, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-implicit-def-clk-ts-role-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 984 B
     * Tracer: hand-generated
     * Event count: 3
     * Trace length: 0
     * </pre>
     */
    CTF2_IMPLICIT_DEF_CLK_TS_ROLE_FROM_CTF_1("/CTF2-implicit-def-clk-ts-role-from-ctf-1", 3, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-multiple-dst-id-fl-ints-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.22 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_MULTIPLE_DST_ID_FL_INTS_FROM_CTF_1("/CTF2-multiple-dst-id-fl-ints-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-multiple-ert-id-fl-ints-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.14 kB
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_MULTIPLE_ERT_ID_FL_INTS_FROM_CTF_1("/CTF2-multiple-ert-id-fl-ints-from-ctf-1", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-no-ers-no-dst-id-fl-ints-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 573 B
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_NO_ERS_NO_DST_ID_FL_INTS_FROM_CTF_1("/CTF2-no-ers-no-dst-id-fl-ints-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-no-ers-with-dst-id-fl-ints-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 789 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_NO_ERS_WITH_DST_ID_FL_INTS_FROM_CTF_1("/CTF2-no-ers-with-dst-id-fl-ints-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-nt-str-align-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 404 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_NT_STR_ALIGN_FROM_CTF_1("/CTF2-nt-str-align-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-nt-str-utf-16be.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 315 B
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_NT_STR_UTF_16BE("/CTF2-nt-str-utf-16be", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-nt-str-utf-16le.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 315 B
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_NT_STR_UTF_16LE("/CTF2-nt-str-utf-16le", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-nt-str-utf-32be.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 333 B
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_NT_STR_UTF_32BE("/CTF2-nt-str-utf-32be", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-nt-str-utf-32le.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 333 B
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_NT_STR_UTF_32LE("/CTF2-nt-str-utf-32le", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-odd-fl-bit-arrays.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 324 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_ODD_FL_BIT_ARRAYS("/CTF2-odd-fl-bit-arrays", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-opts.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.8 kB
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_OPTS("/CTF2-opts", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-content-len-no-pkt-total-len-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 567 B
     * Tracer: hand-generated
     * Event count: 3
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_CONTENT_LEN_NO_PKT_TOTAL_LEN_FROM_CTF_1("/CTF2-pkt-content-len-no-pkt-total-len-from-ctf-1", 3, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-ctx-content-size-nt-str-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 246 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_CTX_CONTENT_SIZE_NT_STR_FROM_CTF_1("/CTF2-pkt-ctx-content-size-nt-str-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-ctx-pkt-size-nt-str-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 245 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_CTX_PKT_SIZE_NT_STR_FROM_CTF_1("/CTF2-pkt-ctx-pkt-size-nt-str-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-disc-er-counter-snap-alt-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.49 kB
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_DISC_ER_COUNTER_SNAP_ALT_FROM_CTF_1("/CTF2-pkt-disc-er-counter-snap-alt-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-disc-er-counter-snap-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 747 B
     * Tracer: hand-generated
     * Event count: 3
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_DISC_ER_COUNTER_SNAP_FROM_CTF_1("/CTF2-pkt-disc-er-counter-snap-from-ctf-1", 3, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-header-magic-nt-str-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 239 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_HEADER_MAGIC_NT_STR_FROM_CTF_1("/CTF2-pkt-header-magic-nt-str-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-header-stream-id-nt-str-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 243 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_HEADER_STREAM_ID_NT_STR_FROM_CTF_1("/CTF2-pkt-header-stream-id-nt-str-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-header-stream-instance-id-nt-str-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 252 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_HEADER_STREAM_INSTANCE_ID_NT_STR_FROM_CTF_1("/CTF2-pkt-header-stream-instance-id-nt-str-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-header-uuid-nt-str-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 238 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_HEADER_UUID_NT_STR_FROM_CTF_1("/CTF2-pkt-header-uuid-nt-str-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-header-uuid-sl-array-of-nt-strs-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 341 B
     * Tracer: hand-generated
     * Event count: 0
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_HEADER_UUID_SL_ARRAY_OF_NT_STRS_FROM_CTF_1("/CTF2-pkt-header-uuid-sl-array-of-nt-strs-from-ctf-1", 0, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-seq-num-alt-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.47 kB
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_SEQ_NUM_ALT_FROM_CTF_1("/CTF2-pkt-seq-num-alt-from-ctf-1", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-seq-num-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 728 B
     * Tracer: hand-generated
     * Event count: 3
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_SEQ_NUM_FROM_CTF_1("/CTF2-pkt-seq-num-from-ctf-1", 3, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-pkt-total-len-no-pkt-content-len-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 564 B
     * Tracer: hand-generated
     * Event count: 3
     * Trace length: 0
     * </pre>
     */
    CTF2_PKT_TOTAL_LEN_NO_PKT_CONTENT_LEN_FROM_CTF_1("/CTF2-pkt-total-len-no-pkt-content-len-from-ctf-1", 3, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-rel-data-loc-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 441 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_REL_DATA_LOC_1("/CTF2-rel-data-loc-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-rel-data-loc-2.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 535 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_REL_DATA_LOC_2("/CTF2-rel-data-loc-2", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-rel-data-loc-3.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 528 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_REL_DATA_LOC_3("/CTF2-rel-data-loc-3", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-rel-data-loc-4.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 622 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_REL_DATA_LOC_4("/CTF2-rel-data-loc-4", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-rel-data-loc-5.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 649 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_REL_DATA_LOC_5("/CTF2-rel-data-loc-5", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-sl-array-empty-structs-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 425 B
     * Tracer: hand-generated
     * Event count: 2
     * Trace length: 0
     * </pre>
     */
    CTF2_SL_ARRAY_EMPTY_STRUCTS_FROM_CTF_1("/CTF2-sl-array-empty-structs-from-ctf-1", 2, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-sl-arrays-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.1 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_SL_ARRAYS_FROM_CTF_1("/CTF2-sl-arrays-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-sl-blob.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 909 B
     * Tracer: hand-generated
     * Event count: unknown
     * Trace length: 0
     * </pre>
     */
    CTF2_SL_BLOB("/CTF2-sl-blob", -1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-sl-strs-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 503 B
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_SL_STRS_FROM_CTF_1("/CTF2-sl-strs-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-std-fl-bit-arrays.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.27 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_STD_FL_BIT_ARRAYS("/CTF2-std-fl-bit-arrays", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-std-fl-bools.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 1.25 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_STD_FL_BOOLS("/CTF2-std-fl-bools", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-std-fl-enums-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 3.5 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_STD_FL_ENUMS_FROM_CTF_1("/CTF2-std-fl-enums-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-std-fl-ints-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 2.42 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_STD_FL_INTS_FROM_CTF_1("/CTF2-std-fl-ints-from-ctf-1", 1, 0),
    /**
     * Data test trace collected from yactfr:
     * https://github.com/eepp/yactfr/blob/master/tests/tests-iter-data/ctf-2/pass-vars-from-ctf-1.streams
     *
     * Please note that this is a data test trace, therefore it does not contain non-data features
     * such as attributes or a preferred display integer base.
     *
     * <pre>
     * Trace Size: 9.01 kB
     * Tracer: hand-generated
     * Event count: 1
     * Trace length: 0
     * </pre>
     */
    CTF2_VARS_FROM_CTF_1("/CTF2-vars-from-ctf-1", 1, 0);

    private final String fTraceName;
    private final int fNbEvent;
    private int fDuration;

    Ctf2TestTrace(String traceName, int nbEvent, int time) {
        fTraceName = traceName;
        fNbEvent = nbEvent;
        fDuration = time;
    }

    public URL getTraceURL() {
        URL url = this.getClass().getResource(fTraceName);
        if (url == null) {
            /* Project configuration problem? */
            throw new IllegalStateException("Test trace not found");
        }
        return url;
    }

    /**
     * Get the number of events for a trace
     *
     * @return the number of events, -1 if irrelevant
     */
    public int getNbEvents() {
        return fNbEvent;
    }

    /**
     * Get the duration in seconds of a trace
     *
     * @return the duration in seconds of a trace, -1 if irrelevant
     */
    public int getDuration() {
        return fDuration;
    }
}
